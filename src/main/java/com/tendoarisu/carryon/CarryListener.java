package com.tendoarisu.carryon;

import org.bukkit.GameMode;
import org.bukkit.FluidCollisionMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Tag;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LeashHitch;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerGameModeChangeEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityUnleashEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.util.RayTraceResult;

import org.bukkit.block.BlockFace;
import org.bukkit.block.data.Directional;
import org.bukkit.block.data.type.WallSign;

import org.bukkit.event.player.PlayerToggleSneakEvent;

public class CarryListener implements Listener {
   private static final String GSIT_PLAYER_SIT_ENTITY_TAG = "GSit_PlayerSitEntity";

   private final CarryOnPlugin plugin;
   private final java.util.Set<String> handledEntityInteractKeys = new java.util.HashSet<>();
   private final java.util.Set<String> handledFenceInteractKeys = new java.util.HashSet<>();
   private final java.util.Set<java.util.UUID> leashToolInventorySuppressionPlayers = new java.util.HashSet<>();

   public CarryListener(CarryOnPlugin plugin) {
      this.plugin = plugin;
   }

   private boolean canPickup(Player player) {
      GameMode gameMode = player.getGameMode();
      return player.hasPermission("carryon.use")
         && gameMode != GameMode.ADVENTURE
         && gameMode != GameMode.SPECTATOR;
   }

   private boolean tryPlaceCarriedAtLookTarget(Player player) {
      RayTraceResult result = player.getWorld().rayTraceBlocks(
         player.getEyeLocation(),
         player.getEyeLocation().getDirection(),
         6.0,
         FluidCollisionMode.NEVER,
         true
      );
      if (result == null || result.getHitBlock() == null || result.getHitBlockFace() == null) {
         return false;
      }

      this.plugin.getCarryManager().placeCarried(player, result.getHitBlock(), result.getHitBlockFace());
      return true;
   }

   private boolean isManagedExternalSeat(Entity entity) {
      return entity.getScoreboardTags().contains(GSIT_PLAYER_SIT_ENTITY_TAG);
   }

   private void releaseUnmanagedPassengersAfterSneak(Player player) {
      this.plugin.getServer().getScheduler().runTask(this.plugin, () -> {
         if (!player.isOnline() || this.plugin.getCarryManager().isCarrying(player)) {
            return;
         }

         for (Entity passenger : new java.util.ArrayList<>(player.getPassengers())) {
            if (passenger instanceof org.bukkit.entity.BlockDisplay || this.isManagedExternalSeat(passenger)) {
               continue;
            }

            player.removePassenger(passenger);
         }
      });
   }

   private boolean shouldSkipDuplicateEntityInteract(Player player, Entity target, EquipmentSlot hand) {
      String key = player.getUniqueId() + ":" + target.getUniqueId() + ":" + hand.name();
      if (!this.handledEntityInteractKeys.add(key)) {
         return true;
      }

      this.plugin.getServer().getScheduler().runTask(this.plugin, () -> this.handledEntityInteractKeys.remove(key));
      return false;
   }

   private String getFenceInteractKey(Player player, Block block, EquipmentSlot hand) {
      return player.getUniqueId()
         + ":"
         + block.getWorld().getUID()
         + ":"
         + block.getX()
         + ":"
         + block.getY()
         + ":"
         + block.getZ()
         + ":"
         + hand.name();
   }

   private boolean shouldSkipDuplicateFenceInteract(Player player, Block block, EquipmentSlot hand) {
      return this.handledFenceInteractKeys.contains(this.getFenceInteractKey(player, block, hand));
   }

   private void rememberFenceInteract(Player player, Block block, EquipmentSlot hand) {
      String key = this.getFenceInteractKey(player, block, hand);
      if (!this.handledFenceInteractKeys.add(key)) {
         return;
      }

      this.plugin.getServer().getScheduler().runTaskLater(this.plugin, () -> this.handledFenceInteractKeys.remove(key), 5L);
   }

   private void suppressInventoryOpenAfterLeashTool(Player player) {
      java.util.UUID playerId = player.getUniqueId();
      this.leashToolInventorySuppressionPlayers.add(playerId);
      this.plugin.getServer().getScheduler().runTask(this.plugin, () -> {
         if (this.leashToolInventorySuppressionPlayers.contains(playerId)
            && player.isOnline()
            && player.getOpenInventory().getType() != org.bukkit.event.inventory.InventoryType.CRAFTING) {
            player.closeInventory();
         }
      });
      this.plugin.getServer().getScheduler().runTaskLater(
         this.plugin,
         () -> this.leashToolInventorySuppressionPlayers.remove(playerId),
         3L
      );
   }

   private boolean handlePlayerEntityInteract(Player player, Entity target, EquipmentSlot hand, boolean eventCancelled) {
      if (hand != EquipmentSlot.HAND) {
         return false;
      }

      Material heldType = player.getInventory().getItemInMainHand().getType();
      if (target instanceof LeashHitch && PlayerLeashVisualManager.isManagedProxy(target)) {
         if (this.shouldSkipDuplicateEntityInteract(player, target, hand)) {
            return true;
         }

         if (heldType == Material.LEAD) {
            return this.plugin.getCarryManager().handleManagedLeashHitchInteract(player, target.getLocation().getBlock());
         }

         return true;
      }

      boolean leashTool = heldType == Material.LEAD || heldType == Material.SHEARS;
      if (eventCancelled && !leashTool) {
         return false;
      }

      if (this.shouldSkipDuplicateEntityInteract(player, target, hand)) {
         return leashTool && target instanceof Player;
      }

      if (heldType == Material.LEAD && target instanceof Player targetPlayer) {
         boolean handled = this.plugin.getCarryManager().togglePlayerLeash(player, targetPlayer);
         if (handled) {
            this.suppressInventoryOpenAfterLeashTool(player);
         }
         return handled;
      }

      if (heldType == Material.SHEARS && target instanceof Player targetPlayer) {
         boolean handled = this.plugin.getCarryManager().cutPlayerLeash(player, targetPlayer);
         if (handled) {
            this.suppressInventoryOpenAfterLeashTool(player);
         }
         return handled;
      }

      if (heldType.isAir()) {
         if (this.plugin.getCarryManager().isCarrying(player)) {
            if (this.plugin.getCarryManager().isCarriedBy(player, target)) {
               this.tryPlaceCarriedAtLookTarget(player);
            } else {
               this.plugin.getCarryManager().placeCarriedOnEntity(player, target);
            }
         } else {
            if (!this.canPickup(player)) {
               return false;
            }

            if (!player.isSneaking()) {
               return false;
            }

            // 修复：触发 EntityDamageByEntityEvent 以检查保护插件（如 Dominion/领地）
            EntityDamageByEntityEvent damageEvent = new EntityDamageByEntityEvent(player, target, EntityDamageByEntityEvent.DamageCause.CUSTOM, 0.0);
            this.plugin.getServer().getPluginManager().callEvent(damageEvent);
            if (damageEvent.isCancelled()) {
               return false;
            }
            // 权限检查通过，手动取消事件以防止触发其他插件的伤害逻辑
            damageEvent.setCancelled(true);

            this.plugin.getCarryManager().pickupEntity(player, target);
         }

         return true;
      }

      return false;
   }

   /**
    * 检查方块周围是否有贴着的告示牌（如 QuickShop 商店）
    */
   private boolean hasAttachedSign(Block block) {
      // 检查 4 个水平方向是否有墙挂告示牌
      BlockFace[] faces = {BlockFace.NORTH, BlockFace.SOUTH, BlockFace.EAST, BlockFace.WEST, BlockFace.UP};
      for (BlockFace face : faces) {
         Block relative = block.getRelative(face);
         if (relative.getState() instanceof org.bukkit.block.Sign) {
            // 如果是上方，且是站立告示牌，则认为已贴附
            if (face == BlockFace.UP && !(relative.getBlockData() instanceof WallSign)) {
               return true;
            }
            // 如果是侧面，且是墙挂告示牌，且朝向指向当前方块，则认为已贴附
            if (relative.getBlockData() instanceof WallSign wallSign) {
               if (wallSign.getFacing() == face) {
                  return true;
               }
            }
         }
      }
      return false;
   }

   @EventHandler
   public void onPlayerToggleSneak(PlayerToggleSneakEvent event) {
      Player player = event.getPlayer();
      // 当玩家开始潜行时
      if (event.isSneaking()) {
         if (this.plugin.getCarryManager().releaseCarriedPlayerOnSneak(player)) {
            return;
         }

         // 如果玩家头上正骑着东西（且不是被搬运的状态）
         if (!player.getPassengers().isEmpty()) {
            this.releaseUnmanagedPassengersAfterSneak(player);
         }
      }
   }

   @EventHandler(priority = EventPriority.LOWEST)
   public void onPlayerInteractEntity(PlayerInteractEntityEvent event) {
      if (this.handlePlayerEntityInteract(event.getPlayer(), event.getRightClicked(), event.getHand(), event.isCancelled())) {
         event.setCancelled(true);
      }
   }

   @EventHandler(priority = EventPriority.LOWEST)
   public void onPlayerInteractAtEntity(PlayerInteractAtEntityEvent event) {
      if (this.handlePlayerEntityInteract(event.getPlayer(), event.getRightClicked(), event.getHand(), event.isCancelled())) {
         event.setCancelled(true);
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
   public void onBlockBreak(BlockBreakEvent event) {
      if (this.plugin.getCarryManager().shouldPreventLeashAnchorBreak(event.getPlayer(), event.getBlock())) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void onBlockInteract(PlayerInteractEvent event) {
      Player player = event.getPlayer();
      if (event.getHand() == EquipmentSlot.HAND) {
         if (event.getAction() == Action.RIGHT_CLICK_BLOCK
            && player.getInventory().getItemInMainHand().getType() == Material.LEAD
            && event.getClickedBlock() != null
            && Tag.FENCES.isTagged(event.getClickedBlock().getType())) {
            if (this.shouldSkipDuplicateFenceInteract(player, event.getClickedBlock(), event.getHand())) {
               event.setCancelled(true);
               return;
            }

            if (this.plugin.getCarryManager().attachLeashedPlayersToFence(player, event.getClickedBlock())) {
               this.rememberFenceInteract(player, event.getClickedBlock(), event.getHand());
               event.setCancelled(true);
               return;
            }
         }

         // 检查玩家是否正在搬运物品
         if (this.plugin.getCarryManager().isCarrying(player)) {
            // 如果正在搬运，尝试放置
            if (event.getAction() == Action.RIGHT_CLICK_BLOCK) {
               if (!player.getInventory().getItemInMainHand().getType().isAir()) {
                  return;
               }

               if (event.getClickedBlock() != null && event.getClickedBlock().getType() != Material.AIR) {
                  // 总是取消交互事件，防止在搬运时打开箱子等 GUI
                  event.setCancelled(true);

                  // 修复：触发 BlockPlaceEvent 以检查玩家是否有权在该位置放置方块
                  Block targetBlock = event.getClickedBlock().getRelative(event.getBlockFace());
                  BlockPlaceEvent placeEvent = new BlockPlaceEvent(targetBlock, targetBlock.getState(), event.getClickedBlock(), player.getInventory().getItemInMainHand(), player, true, EquipmentSlot.HAND);
                  this.plugin.getServer().getPluginManager().callEvent(placeEvent);

                  if (placeEvent.isCancelled()) {
                     return;
                  }
                  // 权限检查通过，手动取消事件以防止触发其他插件的放置逻辑
                  placeEvent.setCancelled(true);

                  this.plugin.getCarryManager().placeCarried(player, event.getClickedBlock(), event.getBlockFace());
               }
            } else if (event.getAction() == Action.RIGHT_CLICK_AIR) {
               if (!player.getInventory().getItemInMainHand().getType().isAir()) {
                  return;
               }

               event.setCancelled(true);
               this.tryPlaceCarriedAtLookTarget(player);
            }
            return;
         }

         // 如果没有搬运，尝试拿起
         if (event.getAction() == Action.RIGHT_CLICK_BLOCK && player.isSneaking() && player.getInventory().getItemInMainHand().getType() == Material.AIR) {
            if (this.canPickup(player)) {
               Block block = event.getClickedBlock();
               if (block != null && !block.getType().isAir()) {
                  // 修复：检查方块周围是否有贴着的告示牌（防止误搬 QuickShop 商店等）
                  if (hasAttachedSign(block)) {
                     return;
                  }

                  // 修复：触发 BlockBreakEvent 以检查保护插件
                  BlockBreakEvent breakEvent = new BlockBreakEvent(block, player);
                  this.plugin.getServer().getPluginManager().callEvent(breakEvent);
                  
                  if (breakEvent.isCancelled()) {
                     return;
                  }
                  // 核心修复：手动取消事件，防止其他插件（如连锁破坏）误以为是真实的方块破坏动作
                  breakEvent.setCancelled(true);

                  // 告示牌特殊处理：告示牌右键通常会打开编辑界面，这里我们提前取消事件并移除方块
                  if (block.getState() instanceof org.bukkit.block.Sign) {
                     event.setCancelled(true);
                  }

                  this.plugin.getCarryManager().pickupBlock(player, block);
                  // 搬起成功后取消事件，防止打开 GUI
                  if (this.plugin.getCarryManager().isCarrying(player)) {
                     event.setCancelled(true);
                  }
               }
            }
         }
      }
   }

   @EventHandler
   public void onPlayerTeleport(PlayerTeleportEvent event) {
      if (event.isCancelled()) return;
      
      this.plugin.getCarryManager().handleTeleport(
          event.getPlayer(), 
          event.getFrom(), 
          event.getTo()
      );
      this.plugin.getServer().getScheduler().runTask(
         this.plugin,
         () -> {
            this.plugin.getCarryManager().handlePlayerLeashTeleport(event.getPlayer());
            this.plugin.getCarryManager().syncPlayerLeashVisualsFor(event.getPlayer());
         }
      );
   }

   @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
   public void onPlayerMove(PlayerMoveEvent event) {
      Location from = event.getFrom();
      Location to = event.getTo();
      if (to == null) {
         return;
      }

      boolean movedPosition = !from.getWorld().equals(to.getWorld())
         || from.getX() != to.getX()
         || from.getY() != to.getY()
         || from.getZ() != to.getZ();
      boolean rotated = from.getYaw() != to.getYaw() || from.getPitch() != to.getPitch();

      if (!movedPosition && !rotated) {
         return;
      }

      if (this.plugin.getConfig().getBoolean("carry-display.immediate-move-sync", true)
         && this.plugin.getCarryManager().isCarrying(event.getPlayer())) {
         this.plugin.getCarryManager().syncCarriedPose(event.getPlayer(), to);
      }

      if (movedPosition) {
         this.plugin.getCarryManager().syncPlayerLeashVisualsFor(event.getPlayer());
      }
   }

   @EventHandler
   public void onPlayerDeath(PlayerDeathEvent event) {
      // 玩家死亡时，强制保存并清理搬运状态
      // 这里的保存会写入 PDC，在大多数现代服务端配置下，PDC 会跨越死亡保留
      this.plugin.getCarryManager().handlePlayerDeath(event.getEntity());
      this.plugin.getCarryManager().saveCarry(event.getEntity());
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onManagedProxyDamage(EntityDamageEvent event) {
      if (PlayerLeashVisualManager.isManagedProxy(event.getEntity())) {
         event.setCancelled(true);
         event.setDamage(0.0);
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onInventoryOpen(InventoryOpenEvent event) {
      if (event.getPlayer() instanceof Player player
         && this.leashToolInventorySuppressionPlayers.contains(player.getUniqueId())) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void onEntityUnleash(EntityUnleashEvent event) {
      if (PlayerLeashVisualManager.isManagedProxy(event.getEntity())) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void onPlayerRespawn(PlayerRespawnEvent event) {
      // 玩家重生后，延迟尝试恢复搬运状态
      org.bukkit.entity.Player player = event.getPlayer();
      new org.bukkit.scheduler.BukkitRunnable() {
         @Override
         public void run() {
            if (player.isOnline()) {
               plugin.getCarryManager().restoreCarry(player);
               plugin.getCarryManager().handlePlayerRespawn(player);
            }
         }
      }.runTaskLater(this.plugin, 10L); // 延迟 10 刻确保重生过程完全结束
   }

   @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
   public void onPlayerGameModeChange(PlayerGameModeChangeEvent event) {
      this.plugin.getServer().getScheduler().runTask(
         this.plugin,
         () -> this.plugin.getCarryManager().handlePlayerGameModeChange(event.getPlayer())
      );
   }

   @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
   public void onPlayerKick(PlayerKickEvent event) {
      this.plugin.getCarryManager().handlePlayerKick(event.getPlayer());
   }

   @EventHandler
   public void onPlayerQuit(PlayerQuitEvent event) {
      this.plugin.getCarryManager().handlePlayerQuit(
         event.getPlayer(),
         event.getReason() != PlayerQuitEvent.QuitReason.DISCONNECTED
      );
      this.plugin.getCarryManager().saveCarry(event.getPlayer());
   }

   @EventHandler
   public void onPlayerJoin(PlayerJoinEvent event) {
      this.plugin.getCarryManager().restoreCarry(event.getPlayer());
      this.plugin.getCarryManager().handlePlayerJoin(event.getPlayer());
   }
}
