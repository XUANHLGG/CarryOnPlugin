package com.tendoarisu.carryon;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.events.PacketEvent;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Axis;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Tameable;
import org.bukkit.entity.Ageable;
import org.bukkit.entity.AbstractHorse;
import org.bukkit.entity.ChestedHorse;
import org.bukkit.inventory.AbstractHorseInventory;
import org.bukkit.inventory.ArmoredHorseInventory;
import org.bukkit.inventory.EntityEquipment;
import org.bukkit.inventory.LlamaInventory;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Llama;
import org.bukkit.entity.Horse;
import org.bukkit.entity.Sittable;
import org.bukkit.entity.Steerable;
import org.bukkit.entity.Spellcaster;
import org.bukkit.entity.Raider;
import org.bukkit.entity.Slime;
import org.bukkit.entity.Zombie;
import org.bukkit.entity.Parrot;
import org.bukkit.entity.Wolf;
import org.bukkit.entity.Cat;
import org.bukkit.entity.Fox;
import org.bukkit.entity.Bee;
import org.bukkit.entity.TropicalFish;
import org.bukkit.entity.Rabbit;
import org.bukkit.entity.Villager;
import org.bukkit.entity.IronGolem;
import org.bukkit.entity.Enderman;
import org.bukkit.entity.Creeper;
import org.bukkit.entity.GlowSquid;
import org.bukkit.entity.Axolotl;
import org.bukkit.entity.Goat;
import org.bukkit.entity.Frog;
import org.bukkit.entity.Tadpole;
import org.bukkit.entity.Allay;
import org.bukkit.entity.Camel;
import org.bukkit.entity.Sniffer;
import org.bukkit.entity.Strider;
import org.bukkit.entity.Piglin;
import org.bukkit.entity.Hoglin;
import org.bukkit.entity.PiglinBrute;
import org.bukkit.entity.Zoglin;
import org.bukkit.entity.Vex;
import org.bukkit.entity.Vindicator;
import org.bukkit.entity.Evoker;
import org.bukkit.entity.Witch;
import org.bukkit.entity.Pillager;
import org.bukkit.entity.Ravager;
import org.bukkit.entity.Illusioner;
import org.bukkit.entity.EnderDragon;
import org.bukkit.entity.Wither;
import org.bukkit.entity.ElderGuardian;
import org.bukkit.entity.Guardian;
import org.bukkit.entity.Shulker;
import org.bukkit.entity.Vex;
import org.bukkit.entity.Skeleton;
import org.bukkit.entity.Stray;
import org.bukkit.entity.WitherSkeleton;
import org.bukkit.entity.Spider;
import org.bukkit.entity.CaveSpider;
import org.bukkit.entity.Silverfish;
import org.bukkit.entity.Blaze;
import org.bukkit.entity.MagmaCube;
import org.bukkit.entity.Ghast;
import org.bukkit.entity.Slime;
import org.bukkit.entity.Ocelot;
import org.bukkit.entity.Mule;
import org.bukkit.entity.Donkey;
import org.bukkit.entity.SkeletonHorse;
import org.bukkit.entity.ZombieHorse;
import org.bukkit.entity.TraderLlama;
import org.bukkit.entity.MushroomCow;
import org.bukkit.entity.Sheep;
import org.bukkit.entity.Pig;
import org.bukkit.entity.Cow;
import org.bukkit.entity.Chicken;
import org.bukkit.entity.Squid;
import org.bukkit.entity.Bat;
import org.bukkit.material.Colorable;
import org.bukkit.ChatColor;
import org.bukkit.DyeColor;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Nameable;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.BlockState;
import org.bukkit.block.Chest;
import org.bukkit.block.CommandBlock;
import org.bukkit.block.Container;
import org.bukkit.block.CreatureSpawner;
import org.bukkit.block.EndGateway;
import org.bukkit.block.Sign;
import org.bukkit.block.sign.Side;
import org.bukkit.block.DoubleChest;
import org.bukkit.inventory.DoubleChestInventory;
import net.coreprotect.CoreProtect;
import net.coreprotect.CoreProtectAPI;
import org.bukkit.plugin.Plugin;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Directional;
import org.bukkit.block.data.Orientable;
import org.bukkit.block.data.Rotatable;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.block.data.type.Chest.Type;
import org.bukkit.entity.BlockDisplay;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Mob;
import org.bukkit.entity.Player;
import org.bukkit.entity.Display.Billboard;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;
import org.bukkit.util.Transformation;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class CarryManager {
   private static final float BLOCK_DISPLAY_SCALE = 0.6F;
   private static final float BLOCK_DISPLAY_OFFSET_X = -0.3F;
   private static final float BLOCK_DISPLAY_OFFSET_Y = -0.3F;
   private static final float BLOCK_DISPLAY_OFFSET_Z = -0.3F;
   private static final float ITEM_DISPLAY_SCALE = 1.0F;
   private static final float ITEM_DISPLAY_OFFSET_X = 0.0F;
   private static final float ITEM_DISPLAY_OFFSET_Y = 0.0F;
   private static final float ITEM_DISPLAY_OFFSET_Z = 0.0F;
   private static final double CARRIED_BLOCK_FORWARD_OFFSET = 0.75D;
   private static final double CARRIED_BLOCK_HEIGHT_OFFSET = 1.05D;
   private static final double CARRIED_ENTITY_FORWARD_OFFSET = 0.72D;
   private static final double CARRIED_ENTITY_CENTER_HEIGHT = 1.05D;
   private static final double CARRIED_PLAYER_FORWARD_OFFSET = 0.6D;
   private static final double CARRIED_PLAYER_HEIGHT_OFFSET = 0.4D;
   private static final String CARRIED_BLOCK_DISPLAY_TAG = "carryon_carried_block_display";
   private static final String CARRY_NO_COLLISION_TEAM_NAME = "carryon_carry_nc";
   private static final int PLAYER_LEASH_ACTION_BAR_KEEPALIVE_TICKS = 20;
   private static final long PLAYER_LEASH_ACTION_BAR_RESTORE_DELAY_TICKS = 45L;
   private static final long OP_INVOLUNTARY_OFFLINE_LEASH_TICKS = 20L * 60L * 5L;

   private static class PlayerLeashData {
      private final UUID holderId;
      private final UUID targetId;
      private Location fenceAnchor;
      private Location offlineHolderAnchor;

      private PlayerLeashData(UUID holderId, UUID targetId) {
         this.holderId = holderId;
         this.targetId = targetId;
      }
   }

   private final CarryOnPlugin plugin;
   private final Map<UUID, Entity> carriedEntities = new HashMap<>();
   private final Map<UUID, ItemStack> carriedBlockData = new HashMap<>();
   private final Map<UUID, BukkitTask> rotationTasks = new HashMap<>();
   private final Map<UUID, UUID> carriedPlayers = new HashMap<>();
   private final Map<UUID, Boolean> carriedPlayerCollidableStates = new HashMap<>();
   private final Map<UUID, Boolean> carriedPlayerInvulnerableStates = new HashMap<>();
   private final Map<UUID, Boolean> carriedEntityGravityStates = new HashMap<>();
   private final Map<UUID, PlayerLeashData> playerLeashes = new HashMap<>();
   private final Map<UUID, Integer> leashStuckTicks = new HashMap<>();
   private final Map<UUID, Location> leashLastLocations = new HashMap<>();
   private final Map<UUID, BukkitTask> playerLeashActionBarRestoreTasks = new HashMap<>();
   private final Map<UUID, BukkitTask> offlineHolderLeashReleaseTasks = new HashMap<>();
   private final Set<UUID> internalActionBarPlayers = new HashSet<>();
   private final Set<UUID> involuntaryOfflineLeashHolders = new HashSet<>();
   private final Set<UUID> internalCarryTeleports = new HashSet<>();
   private final NamespacedKey ITEM_KEY;
   private final NamespacedKey CARRY_TYPE_KEY;
   private final NamespacedKey CARRY_DATA_KEY;
   private final NamespacedKey SIGN_BACK_KEY;
   private final NamespacedKey SPAWNER_TYPE_KEY;
   private final NamespacedKey SPAWNER_DELAY_KEY;
   private final NamespacedKey SPAWNER_MIN_DELAY_KEY;
   private final NamespacedKey SPAWNER_MAX_DELAY_KEY;
   private final NamespacedKey SPAWNER_COUNT_KEY;
   private final NamespacedKey SPAWNER_MAX_ENTITIES_KEY;
   private final NamespacedKey SPAWNER_RANGE_KEY;
   private final NamespacedKey SPAWNER_PLAYER_RANGE_KEY;
   private CoreProtectAPI coreProtectAPI;
   private BukkitTask playerLeashTask;
   private PacketAdapter actionBarPacketListener;
   private int playerLeashActionBarTick;

   public CarryManager(CarryOnPlugin plugin) {
      this.plugin = plugin;
      this.ITEM_KEY = new NamespacedKey(plugin, "carryon_item");
      this.CARRY_TYPE_KEY = new NamespacedKey(plugin, "carry_type");
      this.CARRY_DATA_KEY = new NamespacedKey(plugin, "carry_data");
      this.SIGN_BACK_KEY = new NamespacedKey(plugin, "sign_back");
      this.SPAWNER_TYPE_KEY = new NamespacedKey(plugin, "spawner_type");
      this.SPAWNER_DELAY_KEY = new NamespacedKey(plugin, "spawner_delay");
      this.SPAWNER_MIN_DELAY_KEY = new NamespacedKey(plugin, "spawner_min_delay");
      this.SPAWNER_MAX_DELAY_KEY = new NamespacedKey(plugin, "spawner_max_delay");
      this.SPAWNER_COUNT_KEY = new NamespacedKey(plugin, "spawner_count");
      this.SPAWNER_MAX_ENTITIES_KEY = new NamespacedKey(plugin, "spawner_max_entities");
      this.SPAWNER_RANGE_KEY = new NamespacedKey(plugin, "spawner_range");
      this.SPAWNER_PLAYER_RANGE_KEY = new NamespacedKey(plugin, "spawner_player_range");
      this.setupCoreProtect();
      this.removeStaleCarriedBlockDisplays();
      this.startPlayerLeashTask();
      this.startActionBarPacketListener();
   }

   private void setupCoreProtect() {
      Plugin cp = this.plugin.getServer().getPluginManager().getPlugin("CoreProtect");
      if (cp != null && cp instanceof CoreProtect) {
         this.coreProtectAPI = ((CoreProtect)cp).getAPI();
         if (this.coreProtectAPI != null && !this.coreProtectAPI.isEnabled()) {
            this.coreProtectAPI = null;
         }
      }
   }

   private void startPlayerLeashTask() {
      this.playerLeashTask = (new BukkitRunnable() {
         @Override
         public void run() {
            CarryManager.this.tickPlayerLeashes();
         }
      }).runTaskTimer(this.plugin, 1L, 1L);
   }

   private void startActionBarPacketListener() {
      if (this.plugin.getServer().getPluginManager().getPlugin("ProtocolLib") == null) {
         return;
      }

      this.actionBarPacketListener = new PacketAdapter(
         this.plugin,
         ListenerPriority.MONITOR,
         PacketType.Play.Server.SET_ACTION_BAR_TEXT,
         PacketType.Play.Server.SYSTEM_CHAT
      ) {
         @Override
         public void onPacketSending(PacketEvent event) {
            CarryManager.this.handleActionBarPacket(event);
         }
      };
      ProtocolLibrary.getProtocolManager().addPacketListener(this.actionBarPacketListener);
   }

   private void handleActionBarPacket(PacketEvent event) {
      Player player = event.getPlayer();
      if (player == null
         || !player.isOnline()
         || !this.isActionBarPacket(event)
         || !this.isPlayerLeashParticipant(player)
         || this.internalActionBarPlayers.contains(player.getUniqueId())) {
         return;
      }

      this.schedulePlayerLeashActionBarRestore(player.getUniqueId());
   }

   private boolean isActionBarPacket(PacketEvent event) {
      if (event.getPacketType() == PacketType.Play.Server.SET_ACTION_BAR_TEXT) {
         return true;
      }

      if (event.getPacketType() == PacketType.Play.Server.SYSTEM_CHAT) {
         Boolean overlay = event.getPacket().getBooleans().readSafely(0);
         return Boolean.TRUE.equals(overlay);
      }

      return false;
   }

   private void logBlockBreak(Player player, Block block) {
      if (this.coreProtectAPI != null) {
         this.coreProtectAPI.logRemoval(player.getName(), block.getState());
      }
   }

   private void logBlockPlace(Player player, Block block) {
      if (this.coreProtectAPI != null) {
         this.coreProtectAPI.logPlacement(player.getName(), block.getState());
      }
   }

   public boolean isCarrying(Player player) {
      if (this.carriedEntities.containsKey(player.getUniqueId())) {
         Entity e = this.carriedEntities.get(player.getUniqueId());
         if (e.isValid() && !e.isDead()) {
            return true;
         } else {
            this.removeEntityFromCarryNoCollisionTeams(e);
            this.carriedEntities.remove(player.getUniqueId());
            this.stopRotationTask(player);
            return false;
         }
      } else {
         return false;
      }
   }

   private void removeStaleCarriedBlockDisplays() {
      for (org.bukkit.World world : this.plugin.getServer().getWorlds()) {
         for (BlockDisplay display : world.getEntitiesByClass(BlockDisplay.class)) {
            if (display.getScoreboardTags().contains(CARRIED_BLOCK_DISPLAY_TAG)) {
               display.remove();
            }
         }

         for (ItemDisplay display : world.getEntitiesByClass(ItemDisplay.class)) {
            if (display.getScoreboardTags().contains(CARRIED_BLOCK_DISPLAY_TAG)) {
               display.remove();
            }
         }
      }
   }

   private void addEntityToCarryNoCollisionTeams(Entity entity) {
      this.addEntityToCarryNoCollisionTeam(entity, this.getMainScoreboard());
      for (Player player : this.plugin.getServer().getOnlinePlayers()) {
         this.addEntityToCarryNoCollisionTeam(entity, player.getScoreboard());
      }
   }

   private void addEntityToCarryNoCollisionTeam(Entity entity, Scoreboard scoreboard) {
      Team team = this.getCarryNoCollisionTeam(scoreboard);
      if (team != null) {
         team.addEntry(entity.getUniqueId().toString());
      }
   }

   private void removeEntityFromCarryNoCollisionTeams(Entity entity) {
      this.removeEntityFromCarryNoCollisionTeam(entity, this.getMainScoreboard());
      for (Player player : this.plugin.getServer().getOnlinePlayers()) {
         this.removeEntityFromCarryNoCollisionTeam(entity, player.getScoreboard());
      }
   }

   private void removeEntityFromCarryNoCollisionTeam(Entity entity, Scoreboard scoreboard) {
      if (scoreboard == null) {
         return;
      }

      Team team = scoreboard.getTeam(CARRY_NO_COLLISION_TEAM_NAME);
      if (team != null) {
         team.removeEntry(entity.getUniqueId().toString());
      }
   }

   private Scoreboard getMainScoreboard() {
      if (this.plugin.getServer().getScoreboardManager() == null) {
         return null;
      }

      return this.plugin.getServer().getScoreboardManager().getMainScoreboard();
   }

   private Team getCarryNoCollisionTeam(Scoreboard scoreboard) {
      if (scoreboard == null) {
         return null;
      }

      Team team = scoreboard.getTeam(CARRY_NO_COLLISION_TEAM_NAME);
      if (team == null) {
         team = scoreboard.registerNewTeam(CARRY_NO_COLLISION_TEAM_NAME);
      }

      team.setOption(Team.Option.COLLISION_RULE, Team.OptionStatus.NEVER);
      team.setCanSeeFriendlyInvisibles(false);
      return team;
   }

   public boolean isCarriedBy(Player player, Entity target) {
      Entity carried = this.carriedEntities.get(player.getUniqueId());
      return carried != null && carried.getUniqueId().equals(target.getUniqueId());
   }

   public void syncCarriedPose(Player player) {
      this.syncCarriedPose(player, player.getLocation());
   }

   public void syncCarriedPose(Player player, Location playerLocation) {
      Entity carried = this.carriedEntities.get(player.getUniqueId());
      if (carried != null && carried.isValid() && !carried.isDead()) {
         this.updateCarriedPose(player, carried, playerLocation);
      }
   }

   private boolean isCarriedBlockVisual(Entity entity) {
      return entity instanceof BlockDisplay || entity instanceof ItemDisplay;
   }

   private Material getCarriedBlockVisualMaterial(Entity entity) {
      if (entity instanceof BlockDisplay display) {
         return display.getBlock().getMaterial();
      }

      if (entity instanceof ItemDisplay display && display.getItemStack() != null) {
         return display.getItemStack().getType();
      }

      return Material.AIR;
   }

   public void sendMsg(Player player, String key, String... placeholders) {
      FileConfiguration config = this.plugin.getConfig();
      String prefix = config.getString("messages.prefix", "&8[&6CarryOn&8] &7");
      String msg = config.getString("messages." + key);
      
      if (msg == null || msg.isEmpty()) {
         return;
      }

      for (int i = 0; i < placeholders.length; i += 2) {
         if (i + 1 < placeholders.length) {
            String target = placeholders[i];
            String replacement = placeholders[i + 1];
            msg = msg.replace(target, replacement);
         }
      }

      player.sendMessage(ChatColor.translateAlternateColorCodes('&', prefix + msg));
   }

   private void playConfigSound(Player player, String type) {
      FileConfiguration config = this.plugin.getConfig();
      String soundName = config.getString("sounds." + type);
      if (soundName != null && !soundName.isEmpty()) {
         try {
            Sound sound = Sound.valueOf(soundName);
            float volume = (float)config.getDouble("sounds.volume", 1.0);
            float pitch = (float)config.getDouble("sounds.pitch", 1.0);
            player.playSound(player.getLocation(), sound, volume, pitch);
         } catch (IllegalArgumentException var8) {
            this.plugin.getLogger().warning("Invalid sound in config: " + soundName);
         }
      }
   }

   private boolean isPlayerCarryEnabled() {
      return this.plugin.getConfig().getBoolean("player-carry.enabled", true);
   }

   private boolean isPlayerLeashEnabled() {
      return this.plugin.getConfig().getBoolean("player-leash.enabled", true);
   }

   private boolean isWorldBlacklisted(Player player) {
      return this.plugin.getConfig().getStringList("blacklisted-worlds").contains(player.getWorld().getName());
   }

   private boolean isFence(Block block) {
      return org.bukkit.Tag.FENCES.isTagged(block.getType());
   }

   private boolean isSameBlock(Location location, Block block) {
      return location != null
         && location.getWorld() != null
         && block != null
         && location.getWorld().equals(block.getWorld())
         && location.getBlockX() == block.getX()
         && location.getBlockY() == block.getY()
         && location.getBlockZ() == block.getZ();
   }

   private boolean canUsePlayerLeashFence(Player holder, Block fenceBlock) {
      return this.isPlayerLeashEnabled()
         && this.plugin.getConfig().getBoolean("player-leash.allow-fence-anchor", true)
         && (holder.hasPermission("carryon.playerleash") || holder.hasPermission("carryon.use"))
         && !this.isWorldBlacklisted(holder)
         && this.isFence(fenceBlock);
   }

   private boolean hasPlayerLeashAnchorAt(Block fenceBlock) {
      for (PlayerLeashData leashData : this.playerLeashes.values()) {
         if (this.isSameBlock(leashData.fenceAnchor, fenceBlock)) {
            return true;
         }
      }

      return false;
   }

   private String getKnownPlayerName(UUID playerId) {
      Player player = this.plugin.getServer().getPlayer(playerId);
      if (player != null) {
         return player.getName();
      }

      String name = this.plugin.getServer().getOfflinePlayer(playerId).getName();
      return name != null ? name : playerId.toString().substring(0, 8);
   }

   private boolean hasHeldPlayerLeashes(UUID holderId) {
      for (PlayerLeashData leashData : this.playerLeashes.values()) {
         if (leashData.holderId.equals(holderId)) {
            return true;
         }
      }

      return false;
   }

   private boolean wouldCreatePlayerLeashCycle(UUID holderId, UUID targetId) {
      UUID currentId = holderId;
      Set<UUID> seen = new HashSet<>();
      while (currentId != null && seen.add(currentId)) {
         if (currentId.equals(targetId)) {
            return true;
         }

         PlayerLeashData upstreamLeash = this.playerLeashes.get(currentId);
         currentId = upstreamLeash == null ? null : upstreamLeash.holderId;
      }

      return false;
   }

   private void cancelOfflineHolderLeashRelease(UUID holderId) {
      BukkitTask task = this.offlineHolderLeashReleaseTasks.remove(holderId);
      if (task != null) {
         task.cancel();
      }
   }

   private void scheduleOfflineHolderLeashRelease(UUID holderId) {
      this.cancelOfflineHolderLeashRelease(holderId);
      BukkitTask task = this.plugin.getServer().getScheduler().runTaskLater(
         this.plugin,
         () -> this.releaseOfflineHolderLeashes(holderId),
         OP_INVOLUNTARY_OFFLINE_LEASH_TICKS
      );
      this.offlineHolderLeashReleaseTasks.put(holderId, task);
   }

   private void releaseOfflineHolderLeashes(UUID holderId) {
      this.offlineHolderLeashReleaseTasks.remove(holderId);
      Player holder = this.plugin.getServer().getPlayer(holderId);
      if (holder != null && holder.isOnline()) {
         return;
      }

      for (PlayerLeashData leashData : new java.util.ArrayList<>(this.playerLeashes.values())) {
         if (leashData.holderId.equals(holderId)) {
            this.removePlayerLeash(leashData.targetId);
            Player target = this.plugin.getServer().getPlayer(leashData.targetId);
            if (target != null && target.isOnline()) {
               this.sendActionBar(target, "&e你不再被拴着");
            }
         }
      }
   }

   private void clearOfflineHolderAnchor(UUID holderId) {
      this.cancelOfflineHolderLeashRelease(holderId);
      for (PlayerLeashData leashData : this.playerLeashes.values()) {
         if (leashData.holderId.equals(holderId)) {
            leashData.offlineHolderAnchor = null;
         }
      }
   }

   private void preserveHeldPlayerLeashesAt(Player holder, Location anchor, boolean temporary) {
      boolean preserved = false;
      for (PlayerLeashData leashData : this.playerLeashes.values()) {
         if (leashData.holderId.equals(holder.getUniqueId())) {
            if (leashData.fenceAnchor == null) {
               leashData.offlineHolderAnchor = anchor.clone();
            }
            this.clearPlayerLeashRuntime(leashData.targetId);
            Player target = this.plugin.getServer().getPlayer(leashData.targetId);
            if (target != null && target.isOnline()) {
               this.sendCurrentPlayerLeashActionBar(target);
            }
            preserved = true;
         }
      }

      if (preserved && temporary) {
         this.scheduleOfflineHolderLeashRelease(holder.getUniqueId());
      }
   }

   private void sendActionBar(Player player, String message) {
      this.internalActionBarPlayers.add(player.getUniqueId());
      player.sendActionBar(LegacyComponentSerializer.legacySection().deserialize(
         ChatColor.translateAlternateColorCodes('&', message)
      ));
      this.plugin.getServer().getScheduler().runTask(
         this.plugin,
         () -> this.internalActionBarPlayers.remove(player.getUniqueId())
      );
   }

   private void schedulePlayerLeashActionBarRestore(UUID playerId) {
      BukkitTask existingTask = this.playerLeashActionBarRestoreTasks.remove(playerId);
      if (existingTask != null) {
         existingTask.cancel();
      }

      BukkitTask task = this.plugin.getServer().getScheduler().runTaskLater(this.plugin, () -> {
         this.playerLeashActionBarRestoreTasks.remove(playerId);
         Player player = this.plugin.getServer().getPlayer(playerId);
         if (player != null && player.isOnline()) {
            this.sendCurrentPlayerLeashActionBar(player);
         }
      }, PLAYER_LEASH_ACTION_BAR_RESTORE_DELAY_TICKS);
      this.playerLeashActionBarRestoreTasks.put(playerId, task);
   }

   private boolean isPlayerLeashParticipant(Player player) {
      UUID playerId = player.getUniqueId();
      if (this.playerLeashes.containsKey(playerId)) {
         return true;
      }

      for (PlayerLeashData leashData : this.playerLeashes.values()) {
         if (leashData.holderId.equals(playerId)) {
            return true;
         }
      }

      return false;
   }

   private boolean sendCurrentPlayerLeashActionBar(Player player) {
      PlayerLeashData leashData = this.playerLeashes.get(player.getUniqueId());
      if (leashData != null) {
         Player holder = this.plugin.getServer().getPlayer(leashData.holderId);
         if (leashData.fenceAnchor != null) {
            this.sendActionBar(player, "&e你正被拴在栅栏上");
            return true;
         } else if (holder != null && holder.isOnline()) {
            this.sendActionBar(player, "&e你正被 &f" + holder.getName() + " &e拴着");
            return true;
         } else if (leashData.offlineHolderAnchor != null) {
            this.sendActionBar(player, "&e你正被 &f" + this.getKnownPlayerName(leashData.holderId) + " &e拴着");
            return true;
         }
         return false;
      }

      List<String> targetNames = new java.util.ArrayList<>();
      for (PlayerLeashData heldLeash : this.playerLeashes.values()) {
         if (heldLeash.holderId.equals(player.getUniqueId())) {
            targetNames.add(this.getKnownPlayerName(heldLeash.targetId));
         }
      }

      if (!targetNames.isEmpty()) {
         this.sendActionBar(player, "&e正拴着: &f" + String.join("&7, &f", targetNames));
         return true;
      }

      return false;
   }

   private void sendHolderPlayerLeashActionBar(Player holder, String fallbackMessage) {
      if (!this.sendCurrentPlayerLeashActionBar(holder) && fallbackMessage != null && !fallbackMessage.isEmpty()) {
         this.sendActionBar(holder, fallbackMessage);
      }
   }

   private void keepPlayerLeashActionBarsAlive() {
      Set<UUID> participants = new HashSet<>();
      for (PlayerLeashData leashData : this.playerLeashes.values()) {
         participants.add(leashData.targetId);
         participants.add(leashData.holderId);
      }

      for (UUID participantId : participants) {
         if (this.playerLeashActionBarRestoreTasks.containsKey(participantId)) {
            continue;
         }

         Player participant = this.plugin.getServer().getPlayer(participantId);
         if (participant != null && participant.isOnline()) {
            this.sendCurrentPlayerLeashActionBar(participant);
         }
      }
   }

   private Player getCarrierOfPlayer(Player carriedPlayer) {
      UUID carrierId = this.carriedPlayers.get(carriedPlayer.getUniqueId());
      if (carrierId == null) {
         return null;
      }

      Player carrier = this.plugin.getServer().getPlayer(carrierId);
      if (carrier == null) {
         this.carriedPlayers.remove(carriedPlayer.getUniqueId());
         return null;
      }

      Entity carried = this.carriedEntities.get(carrierId);
      if (!(carried instanceof Player) || !carried.getUniqueId().equals(carriedPlayer.getUniqueId())) {
         this.carriedPlayers.remove(carriedPlayer.getUniqueId());
         return null;
      }

      return carrier;
   }

   public boolean isPlayerBeingCarried(Player player) {
      return this.getCarrierOfPlayer(player) != null;
   }

   private void applyPlayerCarryState(Player carrier, Player carriedPlayer) {
      this.carriedPlayers.put(carriedPlayer.getUniqueId(), carrier.getUniqueId());
      this.carriedPlayerCollidableStates.put(carriedPlayer.getUniqueId(), carriedPlayer.isCollidable());
      this.carriedPlayerInvulnerableStates.put(carriedPlayer.getUniqueId(), carriedPlayer.isInvulnerable());
      this.captureGravityState(carriedPlayer);
      this.addEntityToCarryNoCollisionTeams(carriedPlayer);
      carriedPlayer.setCollidable(false);
      carriedPlayer.setInvulnerable(true);
      carriedPlayer.setGravity(false);
      carriedPlayer.setFallDistance(0.0F);
   }

   private void restorePlayerCarryState(Player carriedPlayer) {
      Boolean collidable = this.carriedPlayerCollidableStates.remove(carriedPlayer.getUniqueId());
      if (collidable != null) {
         carriedPlayer.setCollidable(collidable);
      }

      Boolean invulnerable = this.carriedPlayerInvulnerableStates.remove(carriedPlayer.getUniqueId());
      if (invulnerable != null) {
         carriedPlayer.setInvulnerable(invulnerable);
      }

      this.carriedPlayers.remove(carriedPlayer.getUniqueId());
      this.removeEntityFromCarryNoCollisionTeams(carriedPlayer);
      this.restoreGravityState(carriedPlayer);
      carriedPlayer.setFallDistance(0.0F);
   }

   private Location getPlayerReleaseLocation(Player carrier) {
      Location release = carrier.getLocation().clone().add(0.0, 0.25, 0.0);
      org.bukkit.util.Vector direction = release.getDirection();
      if (direction.lengthSquared() > 0.0001) {
         release.add(direction.normalize().multiply(0.8));
      }
      return release;
   }

   private void releasePlayerCarry(Player carrier, Player carriedPlayer, Location releaseLocation) {
      this.stopRotationTask(carrier);
      carrier.removePassenger(carriedPlayer);
      this.carriedEntities.remove(carrier.getUniqueId());
      this.carriedBlockData.remove(carrier.getUniqueId());
      this.restorePlayerCarryState(carriedPlayer);
      if (releaseLocation != null) {
         carriedPlayer.teleport(releaseLocation);
      }
   }

   public boolean releaseCarriedPlayerOnSneak(Player carriedPlayer) {
      if (!this.plugin.getConfig().getBoolean("player-carry.shift-to-dismount", true)) {
         return false;
      }

      Player carrier = this.getCarrierOfPlayer(carriedPlayer);
      if (carrier == null) {
         return false;
      }

      this.releasePlayerCarry(carrier, carriedPlayer, this.getPlayerReleaseLocation(carrier));
      return true;
   }

   public void handlePlayerStateChange(Player player) {
      Player carrier = this.getCarrierOfPlayer(player);
      if (carrier != null) {
         this.releasePlayerCarry(carrier, player, player.getLocation());
      }

      Entity carried = this.carriedEntities.get(player.getUniqueId());
      if (carried instanceof Player carriedPlayer) {
         this.releasePlayerCarry(player, carriedPlayer, this.getPlayerReleaseLocation(player));
      }

      this.clearPlayerLeashes(player);
   }

   private void clearPlayerLeashRuntime(UUID targetId) {
      this.leashStuckTicks.remove(targetId);
      this.leashLastLocations.remove(targetId);
      BukkitTask actionBarTask = this.playerLeashActionBarRestoreTasks.remove(targetId);
      if (actionBarTask != null) {
         actionBarTask.cancel();
      }
      PlayerLeashVisualManager visualManager = this.plugin.getPlayerLeashVisualManager();
      if (visualManager != null) {
         visualManager.removePlayerLeash(targetId);
      }
   }

   private void removePlayerLeash(UUID targetId) {
      PlayerLeashData removed = this.playerLeashes.remove(targetId);
      this.clearPlayerLeashRuntime(targetId);
      if (removed != null && !this.hasHeldPlayerLeashes(removed.holderId)) {
         this.clearOfflineHolderAnchor(removed.holderId);
      }
   }

   private void clearAllPlayerLeashes() {
      for (UUID targetId : new java.util.ArrayList<>(this.playerLeashes.keySet())) {
         this.removePlayerLeash(targetId);
      }
   }

   private void clearHeldPlayerLeashes(Player holder) {
      for (PlayerLeashData leashData : new java.util.ArrayList<>(this.playerLeashes.values())) {
         if (leashData.holderId.equals(holder.getUniqueId())) {
            this.removePlayerLeash(leashData.targetId);
            Player target = this.plugin.getServer().getPlayer(leashData.targetId);
            if (target != null && target.isOnline()) {
               this.sendActionBar(target, "&e你不再被拴着");
            }
         }
      }
   }

   private void clearPlayerLeashes(Player player) {
      this.removePlayerLeash(player.getUniqueId());
      this.clearHeldPlayerLeashes(player);
   }

   public void handlePlayerKick(Player player) {
      if (player.isOp()) {
         UUID playerId = player.getUniqueId();
         this.involuntaryOfflineLeashHolders.add(playerId);
         this.plugin.getServer().getScheduler().runTaskLater(
            this.plugin,
            () -> this.involuntaryOfflineLeashHolders.remove(playerId),
            100L
         );
      }
   }

   public void handlePlayerQuit(Player player, boolean involuntaryQuit) {
      Player carrier = this.getCarrierOfPlayer(player);
      if (carrier != null) {
         this.releasePlayerCarry(carrier, player, player.getLocation());
      }

      Entity carried = this.carriedEntities.get(player.getUniqueId());
      if (carried instanceof Player carriedPlayer) {
         this.releasePlayerCarry(player, carriedPlayer, this.getPlayerReleaseLocation(player));
      }

      PlayerLeashData leashData = this.playerLeashes.get(player.getUniqueId());
      if (leashData != null) {
         this.clearPlayerLeashRuntime(leashData.targetId);
         Player holder = this.plugin.getServer().getPlayer(leashData.holderId);
         if (holder != null && holder.isOnline()) {
            this.sendCurrentPlayerLeashActionBar(holder);
         }
      }

      boolean involuntaryOffline = involuntaryQuit || this.involuntaryOfflineLeashHolders.remove(player.getUniqueId());
      if (involuntaryOffline && player.isOp()) {
         this.preserveHeldPlayerLeashesAt(player, player.getLocation(), true);
      } else {
         this.clearHeldPlayerLeashes(player);
      }
   }

   public void handlePlayerJoin(Player player) {
      this.involuntaryOfflineLeashHolders.remove(player.getUniqueId());
      this.clearOfflineHolderAnchor(player.getUniqueId());

      PlayerLeashData leashData = this.playerLeashes.get(player.getUniqueId());
      if (leashData != null) {
         Player holder = this.plugin.getServer().getPlayer(leashData.holderId);
         Location anchor = this.getPlayerLeashAnchor(leashData);
         if (anchor == null || this.isWorldBlacklisted(player)) {
            this.removePlayerLeash(leashData.targetId);
         } else {
            if (holder != null && holder.isOnline()) {
               this.syncPlayerLeashVisual(leashData);
            }
            this.sendCurrentPlayerLeashActionBar(player);
            if (holder != null && holder.isOnline()) {
               this.sendCurrentPlayerLeashActionBar(holder);
            }
         }
      }

      boolean holdingPlayers = false;
      for (PlayerLeashData heldLeash : new java.util.ArrayList<>(this.playerLeashes.values())) {
         if (heldLeash.holderId.equals(player.getUniqueId())) {
            holdingPlayers = true;
            Player target = this.plugin.getServer().getPlayer(heldLeash.targetId);
            if (target != null && target.isOnline()) {
               this.syncPlayerLeashVisual(heldLeash);
               this.sendCurrentPlayerLeashActionBar(target);
            }
         }
      }

      if (holdingPlayers) {
         this.sendCurrentPlayerLeashActionBar(player);
      }
   }

   public void handlePlayerDeath(Player player) {
      Player carrier = this.getCarrierOfPlayer(player);
      if (carrier != null) {
         this.releasePlayerCarry(carrier, player, player.getLocation());
      }

      Entity carried = this.carriedEntities.get(player.getUniqueId());
      if (carried instanceof Player carriedPlayer) {
         this.releasePlayerCarry(player, carriedPlayer, this.getPlayerReleaseLocation(player));
      }

      PlayerLeashData leashData = this.playerLeashes.get(player.getUniqueId());
      if (leashData != null) {
         this.clearPlayerLeashRuntime(leashData.targetId);
         Player holder = this.plugin.getServer().getPlayer(leashData.holderId);
         if (holder != null && holder.isOnline()) {
            this.sendCurrentPlayerLeashActionBar(holder);
         }
      }

      if (this.hasHeldPlayerLeashes(player.getUniqueId())) {
         this.preserveHeldPlayerLeashesAt(player, player.getLocation(), false);
      }
   }

   public void handlePlayerRespawn(Player player) {
      this.clearOfflineHolderAnchor(player.getUniqueId());

      PlayerLeashData leashData = this.playerLeashes.get(player.getUniqueId());
      if (leashData != null) {
         this.sendCurrentPlayerLeashActionBar(player);
         this.syncPlayerLeashVisual(leashData);
      }

      boolean holdingPlayers = false;
      for (PlayerLeashData heldLeash : this.playerLeashes.values()) {
         if (heldLeash.holderId.equals(player.getUniqueId())) {
            this.syncPlayerLeashVisual(heldLeash);
            Player target = this.plugin.getServer().getPlayer(heldLeash.targetId);
            if (target != null && target.isOnline()) {
               this.sendCurrentPlayerLeashActionBar(target);
            }
            holdingPlayers = true;
         }
      }

      if (holdingPlayers) {
         this.sendCurrentPlayerLeashActionBar(player);
      }
   }

   public void handlePlayerGameModeChange(Player player) {
      PlayerLeashData leashData = this.playerLeashes.get(player.getUniqueId());
      if (leashData != null) {
         if (player.getGameMode() == GameMode.SPECTATOR) {
            this.clearPlayerLeashRuntime(leashData.targetId);
         } else {
            this.syncPlayerLeashVisual(leashData);
         }
         this.sendCurrentPlayerLeashActionBar(player);
      }

      boolean holdingPlayers = false;
      for (PlayerLeashData heldLeash : this.playerLeashes.values()) {
         if (heldLeash.holderId.equals(player.getUniqueId())) {
            this.syncPlayerLeashVisual(heldLeash);
            holdingPlayers = true;
         }
      }

      if (holdingPlayers) {
         this.sendCurrentPlayerLeashActionBar(player);
      }
   }

   private void syncPlayerLeashVisual(PlayerLeashData leashData) {
      if (leashData == null) {
         return;
      }

      Player holder = this.plugin.getServer().getPlayer(leashData.holderId);
      Player target = this.plugin.getServer().getPlayer(leashData.targetId);
      PlayerLeashVisualManager visualManager = this.plugin.getPlayerLeashVisualManager();
      if (target == null || visualManager == null || (holder == null && leashData.fenceAnchor == null)) {
         return;
      }

      visualManager.syncPlayerLeash(holder, target, leashData.fenceAnchor);
   }

   public void syncPlayerLeashVisualsFor(Player player) {
      PlayerLeashData leashData = this.playerLeashes.get(player.getUniqueId());
      if (leashData != null) {
         this.syncPlayerLeashVisual(leashData);
      }
   }

   public void handlePlayerLeashTeleport(Player player) {
      PlayerLeashData leashData = this.playerLeashes.get(player.getUniqueId());
      if (leashData == null || this.isWorldBlacklisted(player)) {
         return;
      }

      Location anchor = this.getPlayerLeashAnchor(leashData);
      if (anchor == null || anchor.getWorld() == null) {
         this.removePlayerLeash(leashData.targetId);
         return;
      }

      if (!anchor.getWorld().equals(player.getWorld())) {
         this.forcePlayerToLeashAnchor(player, leashData, anchor);
      }
   }

   private Location getPlayerLeashAnchor(PlayerLeashData leashData) {
      if (leashData.fenceAnchor != null) {
         Block anchorBlock = leashData.fenceAnchor.getBlock();
         if (!this.isFence(anchorBlock)) {
            return null;
         }

         return leashData.fenceAnchor.clone();
      }

      if (leashData.offlineHolderAnchor != null) {
         return leashData.offlineHolderAnchor.clone();
      }

      Player holder = this.plugin.getServer().getPlayer(leashData.holderId);
      if (holder == null || !holder.isOnline() || holder.isDead() || this.isWorldBlacklisted(holder)) {
         return null;
      }

      return holder.getLocation().clone();
   }

   private void forcePlayerToLeashAnchor(Player target, PlayerLeashData leashData, Location anchor) {
      if (target.isInsideVehicle()) {
         target.leaveVehicle();
      }

      Location forcedLocation = this.getForcedLeashLocation(anchor, target.getLocation());
      target.teleport(forcedLocation);
      target.setVelocity(new org.bukkit.util.Vector(0.0, 0.0, 0.0));
      target.setFallDistance(0.0F);
      this.leashStuckTicks.remove(leashData.targetId);
      this.leashLastLocations.put(leashData.targetId, forcedLocation.clone());
      this.syncPlayerLeashVisual(leashData);
   }

   public boolean togglePlayerLeash(Player holder, Player target) {
      if (!this.isPlayerLeashEnabled() || holder.equals(target)) {
         return false;
      }

      if (!(holder.hasPermission("carryon.playerleash") || holder.hasPermission("carryon.use"))) {
         this.sendMsg(holder, "no-permission");
         return true;
      }

      if (this.isWorldBlacklisted(holder) || this.isWorldBlacklisted(target)) {
         this.sendMsg(holder, "world-blacklisted");
         return true;
      }

      if (this.wouldCreatePlayerLeashCycle(holder.getUniqueId(), target.getUniqueId())) {
         this.sendActionBar(holder, "&e不能形成拴绳闭环");
         return true;
      }

      PlayerLeashData existing = this.playerLeashes.get(target.getUniqueId());
      if (existing != null) {
         if (!existing.holderId.equals(holder.getUniqueId()) && !holder.hasPermission("carryon.playerleash.others")) {
            this.sendMsg(holder, "no-permission");
            return true;
         }

         if (existing.holderId.equals(holder.getUniqueId())) {
            this.removePlayerLeash(target.getUniqueId());
            this.sendHolderPlayerLeashActionBar(holder, "&e已解除 &f" + target.getName() + " &e的拴绳");
            this.sendActionBar(target, "&e你不再被拴着");
            return true;
         }
      }

      this.playerLeashes.put(target.getUniqueId(), new PlayerLeashData(holder.getUniqueId(), target.getUniqueId()));
      this.syncPlayerLeashVisual(this.playerLeashes.get(target.getUniqueId()));
      this.sendCurrentPlayerLeashActionBar(holder);
      this.sendActionBar(target, "&e你正被 &f" + holder.getName() + " &e拴着");
      return true;
   }

   public boolean cutPlayerLeash(Player actor, Player target) {
      if (!this.isPlayerLeashEnabled()) {
         return false;
      }

      PlayerLeashData leashData = this.playerLeashes.get(target.getUniqueId());
      if (leashData == null) {
         return false;
      }

      if (!leashData.holderId.equals(actor.getUniqueId()) && !actor.hasPermission("carryon.playerleash.others")) {
         this.sendMsg(actor, "no-permission");
         return true;
      }

      Player holder = this.plugin.getServer().getPlayer(leashData.holderId);
      this.removePlayerLeash(target.getUniqueId());
      if (holder != null && holder.isOnline() && holder.equals(actor)) {
         this.sendHolderPlayerLeashActionBar(actor, "&e已剪断 &f" + target.getName() + " &e的拴绳");
      } else {
         this.sendActionBar(actor, "&e已剪断 &f" + target.getName() + " &e的拴绳");
      }
      this.sendActionBar(target, "&e你不再被拴着");
      if (holder != null && holder.isOnline() && !holder.equals(actor)) {
         this.sendHolderPlayerLeashActionBar(holder, "&e你拴着的 &f" + target.getName() + " &e被剪断了");
      }
      return true;
   }

   private boolean reclaimLeashedPlayersFromFence(Player holder, Block fenceBlock) {
      boolean reclaimed = false;
      for (PlayerLeashData leashData : this.playerLeashes.values()) {
         if (leashData.holderId.equals(holder.getUniqueId()) && this.isSameBlock(leashData.fenceAnchor, fenceBlock)) {
            leashData.fenceAnchor = null;
            this.syncPlayerLeashVisual(leashData);
            Player target = this.plugin.getServer().getPlayer(leashData.targetId);
            if (target != null && target.isOnline()) {
               this.sendActionBar(target, "&e你正被 &f" + holder.getName() + " &e拴着");
            }
            reclaimed = true;
         }
      }

      if (reclaimed) {
         this.sendCurrentPlayerLeashActionBar(holder);
      }
      return reclaimed;
   }

   private boolean attachHeldPlayerLeashesToFence(Player holder, Block fenceBlock) {
      Location anchor = fenceBlock.getLocation().add(0.5, 0.5, 0.5);
      boolean attached = false;
      for (PlayerLeashData leashData : this.playerLeashes.values()) {
         if (leashData.holderId.equals(holder.getUniqueId())) {
            leashData.fenceAnchor = anchor.clone();
            this.syncPlayerLeashVisual(leashData);
            Player target = this.plugin.getServer().getPlayer(leashData.targetId);
            if (target != null && target.isOnline()) {
               this.sendActionBar(target, "&e你正被拴在栅栏上");
            }
            attached = true;
         }
      }

      if (attached) {
         this.sendCurrentPlayerLeashActionBar(holder);
      }
      return attached;
   }

   public boolean handleManagedLeashHitchInteract(Player holder, Block fenceBlock) {
      if (!this.isPlayerLeashEnabled() || fenceBlock == null || !this.isFence(fenceBlock)) {
         return false;
      }

      boolean hasManagedAnchor = this.hasPlayerLeashAnchorAt(fenceBlock);
      if (!this.canUsePlayerLeashFence(holder, fenceBlock)) {
         return hasManagedAnchor;
      }

      if (this.reclaimLeashedPlayersFromFence(holder, fenceBlock)) {
         return true;
      }

      return this.attachHeldPlayerLeashesToFence(holder, fenceBlock) || hasManagedAnchor;
   }

   public boolean shouldPreventLeashAnchorBreak(Player player, Block block) {
      if (!this.isPlayerLeashEnabled() || player == null || block == null || !this.isFence(block)) {
         return false;
      }

      PlayerLeashData leashData = this.playerLeashes.get(player.getUniqueId());
      if (leashData != null && this.isSameBlock(leashData.fenceAnchor, block)) {
         this.sendActionBar(player, "&e你不能破坏拴住自己的栅栏");
         return true;
      }

      return false;
   }

   public boolean attachLeashedPlayersToFence(Player holder, Block fenceBlock) {
      if (!this.canUsePlayerLeashFence(holder, fenceBlock)) {
         return false;
      }

      if (this.reclaimLeashedPlayersFromFence(holder, fenceBlock)) {
         return true;
      }

      return this.attachHeldPlayerLeashesToFence(holder, fenceBlock);
   }

   private void tickPlayerLeashes() {
      if (this.playerLeashes.isEmpty()) {
         this.playerLeashActionBarTick = 0;
         return;
      }

      if (!this.isPlayerLeashEnabled()) {
         this.clearAllPlayerLeashes();
         return;
      }

      double maxDistance = this.plugin.getConfig().getDouble("player-leash.max-distance", 8.0);
      double maxDistanceSquared = maxDistance * maxDistance;
      double hardPullDistance = Math.max(maxDistance + 0.75, maxDistance * 1.15);
      double hardPullDistanceSquared = hardPullDistance * hardPullDistance;
      double baseStrength = this.plugin.getConfig().getDouble("player-leash.pull-strength", 0.35);
      boolean keepActionBarsAlive = ++this.playerLeashActionBarTick >= PLAYER_LEASH_ACTION_BAR_KEEPALIVE_TICKS;
      if (keepActionBarsAlive) {
         this.playerLeashActionBarTick = 0;
      }

      for (PlayerLeashData leashData : new java.util.ArrayList<>(this.playerLeashes.values())) {
         Player holder = this.plugin.getServer().getPlayer(leashData.holderId);
         if (holder != null && holder.isOnline() && !holder.isDead() && leashData.offlineHolderAnchor != null) {
            this.clearOfflineHolderAnchor(holder.getUniqueId());
         }

         Player target = this.plugin.getServer().getPlayer(leashData.targetId);
         if (target == null || !target.isOnline()) {
            this.clearPlayerLeashRuntime(leashData.targetId);
            continue;
         }

         if (target.isDead()) {
            this.clearPlayerLeashRuntime(leashData.targetId);
            continue;
         }

         if (this.isWorldBlacklisted(target)) {
            this.removePlayerLeash(leashData.targetId);
            continue;
         }

         if (target.getGameMode() == GameMode.SPECTATOR) {
            this.clearPlayerLeashRuntime(leashData.targetId);
            continue;
         }

         Location anchor = this.getPlayerLeashAnchor(leashData);
         if (anchor == null || anchor.getWorld() == null) {
            this.removePlayerLeash(leashData.targetId);
            continue;
         }

         if (!anchor.getWorld().equals(target.getWorld())) {
            this.forcePlayerToLeashAnchor(target, leashData, anchor);
            continue;
         }

         Location currentLocation = target.getLocation();
         Location previousLocation = this.leashLastLocations.put(leashData.targetId, currentLocation.clone());
         boolean barelyMoved = previousLocation != null
            && previousLocation.getWorld() != null
            && previousLocation.getWorld().equals(currentLocation.getWorld())
            && previousLocation.distanceSquared(currentLocation) < 0.01;

         double distanceSquared = target.getLocation().distanceSquared(anchor);
         if (distanceSquared <= maxDistanceSquared) {
            this.leashStuckTicks.remove(leashData.targetId);
            continue;
         }

         boolean forcedByVehicle = target.isInsideVehicle();
         boolean leashTension = distanceSquared > Math.max(4.0, maxDistanceSquared * 0.7);
         boolean forcedByStuck = barelyMoved && leashTension
            && (target.isOnGround() || target.isSwimming() || target.isGliding() || target.isClimbing());
         int stuckTicks = forcedByStuck ? this.leashStuckTicks.getOrDefault(leashData.targetId, 0) + 1 : 0;
         this.leashStuckTicks.put(leashData.targetId, stuckTicks);

         if (distanceSquared >= hardPullDistanceSquared || forcedByVehicle || stuckTicks >= 4) {
            if (forcedByVehicle) {
               target.leaveVehicle();
            }

            Location forcedLocation = this.getForcedLeashLocation(anchor, currentLocation);
            target.teleport(forcedLocation);
            target.setVelocity(new org.bukkit.util.Vector(0.0, 0.0, 0.0));
            target.setFallDistance(0.0F);
            this.leashStuckTicks.remove(leashData.targetId);
            this.leashLastLocations.put(leashData.targetId, forcedLocation.clone());
            this.syncPlayerLeashVisual(leashData);
            continue;
         }

         org.bukkit.util.Vector pull = anchor.toVector().subtract(currentLocation.toVector());
         double distance = pull.length();
         if (distance <= 0.0001) {
            continue;
         }

         double strength = baseStrength + Math.min(0.35, Math.max(0.0, distance - maxDistance) * 0.03);
         org.bukkit.util.Vector direction = pull.normalize();
         org.bukkit.util.Vector velocity = target.getVelocity().multiply(0.35).add(direction.multiply(strength));
         double verticalDifference = anchor.getY() - currentLocation.getY();
         double verticalPull = 0.0;
         if (verticalDifference > 1.1) {
            verticalPull = Math.min(0.18, verticalDifference * 0.12);
         } else if (!target.isOnGround() && verticalDifference < -1.5) {
            verticalPull = Math.max(-0.12, verticalDifference * 0.08);
         }
         velocity.setY(verticalPull);

         target.setVelocity(velocity);
         target.setFallDistance(0.0F);
      }

      if (keepActionBarsAlive) {
         this.keepPlayerLeashActionBarsAlive();
      }
   }

   private Location getForcedLeashLocation(Location anchor, Location targetLocation) {
      Location forcedLocation = anchor.clone();
      org.bukkit.util.Vector offset = targetLocation.toVector().subtract(anchor.toVector());
      offset.setY(0.0);
      if (offset.lengthSquared() <= 0.0001) {
         offset = new org.bukkit.util.Vector(0.0, 0.0, 1.0);
      } else {
         offset.normalize();
      }

      forcedLocation.add(offset.multiply(1.2));
      forcedLocation.setY(anchor.getY() + 0.2);
      forcedLocation.setYaw(targetLocation.getYaw());
      forcedLocation.setPitch(targetLocation.getPitch());
      return forcedLocation;
   }

   public void shutdownPlayerLeashes() {
      if (this.playerLeashTask != null) {
         this.playerLeashTask.cancel();
         this.playerLeashTask = null;
      }

      if (this.actionBarPacketListener != null && this.plugin.getServer().getPluginManager().getPlugin("ProtocolLib") != null) {
         ProtocolLibrary.getProtocolManager().removePacketListener(this.actionBarPacketListener);
         this.actionBarPacketListener = null;
      }

      for (BukkitTask task : this.playerLeashActionBarRestoreTasks.values()) {
         task.cancel();
      }
      this.playerLeashActionBarRestoreTasks.clear();
      for (BukkitTask task : this.offlineHolderLeashReleaseTasks.values()) {
         task.cancel();
      }
      this.offlineHolderLeashReleaseTasks.clear();
      this.involuntaryOfflineLeashHolders.clear();
      this.internalActionBarPlayers.clear();
      this.clearAllPlayerLeashes();
   }

   public void pickupEntity(Player player, Entity target) {
      if (!this.isCarrying(player)) {
         if (this.isPlayerBeingCarried(player)) {
            return;
         }

         List<String> blacklistedWorlds = this.plugin.getConfig().getStringList("blacklisted-worlds");
         if (blacklistedWorlds.contains(player.getWorld().getName())) {
            this.sendMsg(player, "world-blacklisted");
         } else if (this.checkWhitelistEntity(target)) {
            if (target instanceof Player targetPlayer) {
               if (!this.isPlayerCarryEnabled() || !(player.hasPermission("carryon.playercarry") || player.hasPermission("carryon.use"))) {
                  this.sendMsg(player, "no-permission");
                  return;
               }

               if (targetPlayer.equals(player)
                  || targetPlayer.isInsideVehicle()
                  || this.isPlayerBeingCarried(targetPlayer)
                  || this.isCarrying(targetPlayer)) {
                  return;
               }

               this.applyPlayerCarryState(player, targetPlayer);
               this.carriedEntities.put(player.getUniqueId(), targetPlayer);
               this.startRotationTask(player, targetPlayer);
               this.playConfigSound(player, "pickup");
               return;
            }

            this.processData(target);
            this.carriedEntities.put(player.getUniqueId(), target);
            this.startRotationTask(player, target);
            this.playConfigSound(player, "pickup");
            // 删掉 pickup-success 提示消息
         }
      }
   }

   public void placeCarriedOnEntity(Player player, Entity targetBase) {
      if (this.isCarrying(player)) {
         if (!this.plugin.getConfig().getBoolean("mob-stacking.enabled")) {
            this.sendMsg(player, "no-permission");
         } else {
            Entity carried = this.carriedEntities.get(player.getUniqueId());
            if (carried != null && carried.isValid()) {
               if (!this.isCarriedBlockVisual(carried)) {
                  if (carried instanceof Player carriedPlayer) {
                     this.releasePlayerCarry(player, carriedPlayer, targetBase.getLocation().clone().add(0.0, 1.0, 0.0));
                     this.playConfigSound(player, "place");
                     return;
                  }

                  // 修复：防止实体骑乘自身导致崩溃
                  if (carried.equals(targetBase)) {
                     return;
                  }

                  Entity top = targetBase;
                  
                  // 检查堆叠层级中的所有实体，防止循环骑乘
                  while (!top.getPassengers().isEmpty()) {
                     top = (Entity)top.getPassengers().get(0);
                     if (top.equals(carried)) {
                        return; // 如果搬运的实体已经在堆叠塔中，直接返回
                     }
                  }

                  int maxStackSize = this.plugin.getConfig().getInt("mob-stacking.max-stack-size", 5);
                  int targetDepth = this.getStackDepth(targetBase);
                  int carriedDepth = this.getStackDepth(carried);
                  if (maxStackSize >= 0 && targetDepth + carriedDepth > maxStackSize) {
                     this.sendMsg(player, "stack-full");
                     return;
                  }

                  this.stopRotationTask(player);
                  player.removePassenger(carried);
                  top.addPassenger(carried);
                  this.restoreStack(carried);
                  this.carriedEntities.remove(player.getUniqueId());
                  this.carriedBlockData.remove(player.getUniqueId());
                  this.playConfigSound(player, "place");
                  // 删掉 stack-success 提示消息
               }
            }
         }
      }
   }

   private boolean checkWhitelistEntity(Entity target) {
      List<String> whitelist = this.plugin.getConfig().getStringList("allowed-entities");
      for (String allowed : whitelist) {
         String normalized = allowed.trim();
         if (normalized.equalsIgnoreCase("ALL")) {
            return target instanceof LivingEntity;
         }

         if (normalized.equalsIgnoreCase(target.getType().name())) {
            return true;
         }
      }

      return false;
   }

   private void processData(Entity target) {
      if (target instanceof Player) {
         return;
      }

      this.captureGravityState(target);
      this.addEntityToCarryNoCollisionTeams(target);
      target.setGravity(false);
      target.setFallDistance(0.0F);
      target.setVelocity(new org.bukkit.util.Vector(0.0, 0.0, 0.0));

      if (target instanceof LivingEntity) {
         ((LivingEntity)target).setAI(false);
         if (target instanceof Mob) {
            ((Mob)target).setAware(false);
         }

         ((LivingEntity)target).setCollidable(false);
         ((LivingEntity)target).setInvulnerable(true);
      }
      
      // 递归处理所有乘客
      for (Entity passenger : target.getPassengers()) {
         processData(passenger);
      }
   }

   public void pickupBlock(Player player, Block block) {
      if (!this.isCarrying(player)) {
         List<String> blacklistedWorlds = this.plugin.getConfig().getStringList("blacklisted-worlds");
         if (blacklistedWorlds.contains(player.getWorld().getName())) {
            this.sendMsg(player, "world-blacklisted");
         } else if (block.getType() != Material.AIR && block.getType().isBlock()) {
            List<String> whitelist = this.plugin.getConfig().getStringList("allowed-blocks");
            String typeName = block.getType().name();
            boolean isAllowed = whitelist.contains(typeName);
            
            // 特殊处理告示牌：支持所有类型的告示牌
            if (!isAllowed) {
               if (typeName.endsWith("_SIGN") || typeName.endsWith("_WALL_SIGN") || 
                   typeName.endsWith("_HANGING_SIGN") || typeName.endsWith("_WALL_HANGING_SIGN")) {
                  isAllowed = true;
               }
            }

            if (isAllowed) {
                  // 强制权限检查：命令方块必须是 OP 且处于创造模式才能操作（参考原版逻辑）
                  if (isCommandBlock(block.getType())) {
                     if (!player.isOp()) {
                        this.sendMsg(player, "no-permission");
                        return;
                     }
                  }

                  Material mat = block.getType();
                  BlockData originalData = block.getBlockData();
                  BlockState originalState = block.getState();
                  
                  // 记录 CoreProtect 日志
                  this.logBlockBreak(player, block);
                  
                  // 在生成显示实体前先删除原方块，防止 GUI 闪烁
                  // 只有下界传送门不需要物理更新，防止整个传送门破碎
                  block.setType(Material.AIR, mat != Material.NETHER_PORTAL);
                  
                  Location loc = player.getLocation();
                  Entity display = this.createCarriedBlockVisual(loc, mat, originalData);
               
               // 修复：确保使用合法的物品材质，避免 OAK_WALL_SIGN 等报错
               Material itemMat = getItemMaterial(mat);
               ItemStack storageItem = new ItemStack(itemMat);
               
               // 修复：记录告示牌是否是从背面搬起的
               boolean isBackSide = false;
               if (originalState instanceof Sign) {
                   isBackSide = isLookingAtBack(player, originalData);
               }

               if (storageItem.getItemMeta() instanceof BlockStateMeta bsm) {
                  // 在 Meta 中记录背面状态
                  if (isBackSide) {
                      bsm.getPersistentDataContainer().set(SIGN_BACK_KEY, PersistentDataType.BYTE, (byte)1);
                  }
                  
                  // 修复：针对刷怪笼，除了 BlockStateMeta 外，额外在 PDC 中存储关键属性作为备份
                  if (originalState instanceof CreatureSpawner spawner) {
                      bsm.getPersistentDataContainer().set(SPAWNER_TYPE_KEY, PersistentDataType.STRING, spawner.getSpawnedType().name());
                      bsm.getPersistentDataContainer().set(SPAWNER_DELAY_KEY, PersistentDataType.INTEGER, spawner.getDelay());
                      bsm.getPersistentDataContainer().set(SPAWNER_MIN_DELAY_KEY, PersistentDataType.INTEGER, spawner.getMinSpawnDelay());
                      bsm.getPersistentDataContainer().set(SPAWNER_MAX_DELAY_KEY, PersistentDataType.INTEGER, spawner.getMaxSpawnDelay());
                      bsm.getPersistentDataContainer().set(SPAWNER_COUNT_KEY, PersistentDataType.INTEGER, spawner.getSpawnCount());
                      bsm.getPersistentDataContainer().set(SPAWNER_MAX_ENTITIES_KEY, PersistentDataType.INTEGER, spawner.getMaxNearbyEntities());
                      bsm.getPersistentDataContainer().set(SPAWNER_RANGE_KEY, PersistentDataType.INTEGER, spawner.getSpawnRange());
                      bsm.getPersistentDataContainer().set(SPAWNER_PLAYER_RANGE_KEY, PersistentDataType.INTEGER, spawner.getRequiredPlayerRange());
                  }

                  BlockState stateToStore = originalState;
                  // 特殊处理大箱子：只获取当前半个箱子的物品
                  if (originalState instanceof Chest chest && chest.getInventory() instanceof DoubleChestInventory dci) {
                     // 创建一个临时的单箱子状态来存储，防止清理掉另一半
                     ItemStack[] singleContents;
                     if (dci.getLeftSide().getHolder().equals(chest)) {
                        singleContents = dci.getLeftSide().getContents();
                     } else {
                        singleContents = dci.getRightSide().getContents();
                     }
                     // 我们需要克隆一份 BlockState 以免修改 live block
                     bsm.setBlockState(originalState);
                     if (bsm.getBlockState() instanceof Container containerToStore) {
                        containerToStore.getInventory().setContents(singleContents);
                        bsm.setBlockState(containerToStore);
                     }
                  } else {
                     bsm.setBlockState(originalState);
                  }
                  storageItem.setItemMeta(bsm);
               }

               if (originalState instanceof Container container) {
                  // 如果是大箱子，只清空当前被搬起的那一半
                  if (container.getInventory() instanceof DoubleChestInventory dci) {
                     if (dci.getLeftSide().getHolder().equals(container)) {
                        dci.getLeftSide().clear();
                     } else {
                        dci.getRightSide().clear();
                     }
                  } else {
                     container.getInventory().clear();
                  }
                  originalState.update();
               }

               // block.setType(Material.AIR); // 已提前执行
               this.carriedEntities.put(player.getUniqueId(), display);
               this.carriedBlockData.put(player.getUniqueId(), storageItem);
               this.startRotationTask(player, display);

               // 额外在玩家自身的 PDC 中也存一份备份，防止 ItemStack 序列化/反序列化彻底损坏数据
               player.getPersistentDataContainer().set(new NamespacedKey(this.plugin, "last_carry_mat"), PersistentDataType.STRING, mat.name());

               this.playConfigSound(player, "pickup");
               // 删掉 pickup-success 提示消息
            }
         }
      }
   }

   public void placeCarried(Player player, Block targetBlock, BlockFace face) {
      if (this.isCarrying(player)) {
         Entity carried = this.carriedEntities.get(player.getUniqueId());
         if (carried != null && carried.isValid()) {
            Block placeLoc;
            // 逻辑修复：如果点击的方块本身是可替换的（如草），则直接替换该方块
            // 否则（如点击石头侧面），则放在相邻位置
            if (targetBlock.isReplaceable()) {
               placeLoc = targetBlock;
            } else {
               placeLoc = targetBlock.getRelative(face);
            }

            // 最终检查目标位置是否可放置
            if (placeLoc.getType().isAir() || placeLoc.isReplaceable()) {
               this.stopRotationTask(player);
               Location targetLoc = placeLoc.getLocation().add(0.5, 0.0, 0.5);
               if (carried instanceof LivingEntity mob) {
                  player.removePassenger(mob);
                  // 修复：必须先传送到底层实体，再递归传送所有乘客
                  teleportStack(mob, targetLoc);
                  
                  // 延迟一帧执行恢复，确保 teleport 完全生效且客户端同步
                  new BukkitRunnable() {
                      @Override
                      public void run() {
                          CarryManager.this.restoreStack(mob);
                      }
                  }.runTaskLater(this.plugin, 1L);
                  
                  this.playConfigSound(player, "place");
                  // 删掉 place-success 提示消息
               } else if (this.isCarriedBlockVisual(carried)) {
                   // 获取存储的数据
                   ItemStack storageItem = this.carriedBlockData.get(player.getUniqueId());
               Material mat = this.getCarriedBlockVisualMaterial(carried);
               
               // 核心修复：优先从玩家 PDC 备份中检查原始材质（最可靠的来源）
               NamespacedKey matKey = new NamespacedKey(this.plugin, "last_carry_mat");
               if (player.getPersistentDataContainer().has(matKey, PersistentDataType.STRING)) {
                   String matName = player.getPersistentDataContainer().get(matKey, PersistentDataType.STRING);
                   if (matName != null) {
                       try {
                           mat = Material.valueOf(matName);
                       } catch (Exception ignored) {}
                   }
               }

               // 如果 display 渲染的是 AIR（如末地传送门），则尝试从存储数据中恢复真实材质
               if (mat == Material.AIR && storageItem != null && storageItem.getItemMeta() instanceof BlockStateMeta bsm) {
                       Material realMat = bsm.getBlockState().getType();
                       if (realMat != Material.AIR) {
                           mat = realMat;
                       }
                   }
                   
                   // 再次从 PDC 备份中检查原始材质（防止 BlockStateMeta 也失效）
                   if (mat == Material.AIR || mat == Material.BARRIER) {
                       if (storageItem != null && storageItem.getItemMeta() != null) {
                           String origName = storageItem.getItemMeta().getPersistentDataContainer().get(new NamespacedKey(this.plugin, "original_material"), PersistentDataType.STRING);
                           if (origName != null) {
                               try {
                                   mat = Material.valueOf(origName);
                               } catch (Exception ignored) {}
                           }
                       }
                   }

                   // 强制权限检查：放下命令方块必须是 OP
                   if (isCommandBlock(mat)) {
                      if (!player.isOp()) {
                         this.sendMsg(player, "no-permission");
                         return;
                      }
                   }
                   
                   // 如果目标位置是草、花等，setType(mat) 会自动替换它
                  // 修复：告示牌放置时的材质转换（地面/墙面/悬挂）
                  Material placeMat = mat;
                  String matName = mat.name();
                  if (matName.endsWith("_SIGN") || matName.endsWith("_WALL_SIGN") || 
                      matName.endsWith("_HANGING_SIGN") || matName.endsWith("_WALL_HANGING_SIGN")) {
                     
                     String baseName = matName.replace("_WALL_HANGING_SIGN", "").replace("_HANGING_SIGN", "").replace("_WALL_SIGN", "").replace("_SIGN", "");
                     
                     if (face == BlockFace.UP) {
                        // 放在顶面 -> 地面告示牌
                        placeMat = Material.valueOf(baseName + "_SIGN");
                     } else if (face == BlockFace.DOWN) {
                        // 放在底面 -> 悬挂告示牌 (如果支持)
                        try {
                           placeMat = Material.valueOf(baseName + "_HANGING_SIGN");
                        } catch (Exception e) {
                           placeMat = Material.valueOf(baseName + "_SIGN");
                        }
                     } else {
                        // 放在侧面 -> 墙面告示牌 或 墙面悬挂告示牌
                        if (matName.contains("HANGING")) {
                           placeMat = Material.valueOf(baseName + "_WALL_HANGING_SIGN");
                        } else {
                           placeMat = Material.valueOf(baseName + "_WALL_SIGN");
                        }
                     }
                  }

                  placeLoc.setType(placeMat, mat != Material.NETHER_PORTAL);
                  
                  // 获取存储的数据以检查是否是背面
                  boolean isBackSide = false;
                  if (storageItem != null && storageItem.getItemMeta() != null) {
                      isBackSide = storageItem.getItemMeta().getPersistentDataContainer().has(SIGN_BACK_KEY, PersistentDataType.BYTE);
                  }

                  // 修复：处理方块朝向，使其面对玩家
                  BlockData blockData = placeLoc.getBlockData();
                  
                  if (blockData instanceof Orientable orientable && mat == Material.NETHER_PORTAL) {
                      // 修复：反转下界传送门的方向逻辑，使其与玩家视角一致
                      float yaw = player.getLocation().getYaw();
                      if (yaw < 0) yaw += 360;
                      // 原逻辑：(yaw >= 45 && yaw < 135) || (yaw >= 225 && yaw < 315) 设置为 X
                      // 现反转：如果是面朝东西方向（45-135 或 225-315），设置为 Z 轴
                      if ((yaw >= 45 && yaw < 135) || (yaw >= 225 && yaw < 315)) {
                          orientable.setAxis(Axis.Z);
                      } else {
                          orientable.setAxis(Axis.X);
                      }
                      placeLoc.setBlockData(orientable, false);
                  } else if (blockData instanceof Orientable orientable) {
                      if (face == BlockFace.UP || face == BlockFace.DOWN) {
                          orientable.setAxis(Axis.Y);
                      } else if (face == BlockFace.NORTH || face == BlockFace.SOUTH) {
                          orientable.setAxis(Axis.Z);
                      } else {
                          orientable.setAxis(Axis.X);
                      }
                      placeLoc.setBlockData(orientable, false);
                  } else if (blockData instanceof Rotatable rotatable) {
                      // 处理 16 方向旋转（地面告示牌）
                      float yaw = player.getLocation().getYaw() + 180;
                      if (isBackSide) yaw += 180; // 如果是背面，再旋转 180 度

                      if (yaw < 0) yaw += 360;
                      if (yaw >= 360) yaw -= 360;
                      
                      // 将 0-360 映射到 0-15 (16个方向)
                      int rotation = Math.round(yaw / 22.5f) % 16;
                      BlockFace[] faces = {
                          BlockFace.SOUTH, BlockFace.SOUTH_SOUTH_WEST, BlockFace.SOUTH_WEST, BlockFace.WEST_SOUTH_WEST,
                          BlockFace.WEST, BlockFace.WEST_NORTH_WEST, BlockFace.NORTH_WEST, BlockFace.NORTH_NORTH_WEST,
                          BlockFace.NORTH, BlockFace.NORTH_NORTH_EAST, BlockFace.NORTH_EAST, BlockFace.EAST_NORTH_EAST,
                          BlockFace.EAST, BlockFace.EAST_SOUTH_EAST, BlockFace.SOUTH_EAST, BlockFace.SOUTH_SOUTH_EAST
                      };
                      rotatable.setRotation(faces[rotation]);
                      placeLoc.setBlockData(rotatable);
                  } else if (blockData instanceof Directional directional) {
                      // 处理 4/6 方向旋转（墙面、箱子等）
                      float yaw = player.getLocation().getYaw();
                      if (isBackSide) yaw += 180; // 如果是背面，再旋转 180 度

                      BlockFace playerFace;
                      if (yaw < 0) yaw += 360;
                      if (yaw >= 315 || yaw < 45) playerFace = BlockFace.SOUTH;
                      else if (yaw >= 45 && yaw < 135) playerFace = BlockFace.WEST;
                      else if (yaw >= 135 && yaw < 225) playerFace = BlockFace.NORTH;
                      else playerFace = BlockFace.EAST;
                      
                      BlockFace facing = playerFace.getOppositeFace();
                      
                      // 修复：潜影盒放置朝向遵循原版逻辑（底部贴着点击面）
                      if (mat.name().endsWith("SHULKER_BOX")) {
                          directional.setFacing(face);
                      } else if (blockData instanceof org.bukkit.block.data.type.WallSign || 
                          blockData instanceof org.bukkit.block.data.type.WallHangingSign) {
                          // 墙面告示牌必须水平
                          directional.setFacing(face == BlockFace.UP || face == BlockFace.DOWN ? facing : face);
                      } else {
                          directional.setFacing(facing);
                      }
                      
                  // 修复大箱子合并：如果是箱子，检查左右是否有相同类型的箱子并尝试合并
                  if (blockData instanceof org.bukkit.block.data.type.Chest chestData) {
                      // 如果玩家潜行，则不合并（符合原版逻辑）
                      if (player.isSneaking()) {
                          chestData.setType(Type.SINGLE);
                      } else {
                          facing = directional.getFacing();
                          BlockFace leftFace = getLeftFace(facing);
                          BlockFace rightFace = getRightFace(facing);
                          
                          Block leftBlock = placeLoc.getRelative(leftFace);
                          Block rightBlock = placeLoc.getRelative(rightFace);
                          
                          // 优先尝试与玩家点击的那个方块合并
                          boolean merged = false;
                          if (leftBlock.equals(targetBlock)) {
                              merged = tryMergeChest(placeLoc, leftBlock, chestData, Type.RIGHT, Type.LEFT);
                          } else if (rightBlock.equals(targetBlock)) {
                              merged = tryMergeChest(placeLoc, rightBlock, chestData, Type.LEFT, Type.RIGHT);
                          }
                          
                          // 如果没合并成功（或者点击的不是箱子），再按默认顺序尝试
                          if (!merged) {
                              if (!tryMergeChest(placeLoc, leftBlock, chestData, Type.RIGHT, Type.LEFT)) {
                                  tryMergeChest(placeLoc, rightBlock, chestData, Type.LEFT, Type.RIGHT);
                              }
                          }
                      }
                  }
                      
                      placeLoc.setBlockData(blockData, mat != Material.NETHER_PORTAL);
                  }

                  // 放置成功后清理玩家 PDC 备份
                  player.getPersistentDataContainer().remove(new NamespacedKey(this.plugin, "last_carry_mat"));

                  if (storageItem == null) {
                     this.logBlockPlace(player, placeLoc);
                     carried.remove();
                     return;
                  }

                  // 提取数据恢复逻辑，改为同步执行
                  boolean placementLogged = false;
                  if (storageItem.getItemMeta() instanceof BlockStateMeta bsm) {
                     BlockState storedData = bsm.getBlockState();
                     BlockState liveState = placeLoc.getState(false);
                     
                     if (storedData instanceof Nameable n1 && liveState instanceof Nameable n2 && n1.customName() != null) {
                        n2.customName(n1.customName());
                     }

                     // 处理命令方块数据恢复
                     if (storedData instanceof CommandBlock sCB && liveState instanceof CommandBlock lCB) {
                        lCB.setCommand(sCB.getCommand());
                     }

                     // 处理末地折跃门数据恢复
                     if (storedData instanceof EndGateway sEG && liveState instanceof EndGateway lEG) {
                        lEG.setExitLocation(sEG.getExitLocation());
                        lEG.setExactTeleport(sEG.isExactTeleport());
                        lEG.setAge(sEG.getAge());
                     }

                     // 处理刷怪笼数据恢复
                     if (liveState instanceof CreatureSpawner lCS) {
                        // 优先从 PDC (PersistentDataContainer) 中恢复备份数据
                        var pdc = bsm.getPersistentDataContainer();
                        if (pdc.has(SPAWNER_TYPE_KEY, PersistentDataType.STRING)) {
                           try {
                              String typeName = pdc.get(SPAWNER_TYPE_KEY, PersistentDataType.STRING);
                              if (typeName != null) {
                                 lCS.setSpawnedType(EntityType.valueOf(typeName));
                              }
                              
                              if (pdc.has(SPAWNER_DELAY_KEY, PersistentDataType.INTEGER)) 
                                 lCS.setDelay(pdc.get(SPAWNER_DELAY_KEY, PersistentDataType.INTEGER));
                              if (pdc.has(SPAWNER_MIN_DELAY_KEY, PersistentDataType.INTEGER))
                                 lCS.setMinSpawnDelay(pdc.get(SPAWNER_MIN_DELAY_KEY, PersistentDataType.INTEGER));
                              if (pdc.has(SPAWNER_MAX_DELAY_KEY, PersistentDataType.INTEGER))
                                 lCS.setMaxSpawnDelay(pdc.get(SPAWNER_MAX_DELAY_KEY, PersistentDataType.INTEGER));
                              if (pdc.has(SPAWNER_COUNT_KEY, PersistentDataType.INTEGER))
                                 lCS.setSpawnCount(pdc.get(SPAWNER_COUNT_KEY, PersistentDataType.INTEGER));
                              if (pdc.has(SPAWNER_MAX_ENTITIES_KEY, PersistentDataType.INTEGER))
                                 lCS.setMaxNearbyEntities(pdc.get(SPAWNER_MAX_ENTITIES_KEY, PersistentDataType.INTEGER));
                              if (pdc.has(SPAWNER_RANGE_KEY, PersistentDataType.INTEGER))
                                 lCS.setSpawnRange(pdc.get(SPAWNER_RANGE_KEY, PersistentDataType.INTEGER));
                              if (pdc.has(SPAWNER_PLAYER_RANGE_KEY, PersistentDataType.INTEGER))
                                 lCS.setRequiredPlayerRange(pdc.get(SPAWNER_PLAYER_RANGE_KEY, PersistentDataType.INTEGER));
                                 
                              lCS.update(true, false);
                           } catch (Exception e) {
                              plugin.getLogger().warning("Failed to recover spawner from PDC: " + e.getMessage());
                           }
                        } else if (storedData instanceof CreatureSpawner sCS) {
                           // 如果 PDC 没有备份，回退到原有的 BlockState 恢复逻辑
                           try {
                               lCS.setSpawnedEntity(sCS.getSpawnedEntity());
                           } catch (Throwable ignored) {
                               lCS.setSpawnedType(sCS.getSpawnedType());
                           }
                           
                           lCS.setDelay(sCS.getDelay());
                           lCS.setMinSpawnDelay(sCS.getMinSpawnDelay());
                           lCS.setMaxSpawnDelay(sCS.getMaxSpawnDelay());
                           lCS.setSpawnCount(sCS.getSpawnCount());
                           lCS.setMaxNearbyEntities(sCS.getMaxNearbyEntities());
                           lCS.setRequiredPlayerRange(sCS.getRequiredPlayerRange());
                           lCS.setSpawnRange(sCS.getSpawnRange());
                           lCS.update(true, false);
                        }
                        
                        // 1-tick 延迟兜底更新，确保数据最终生效
                        new BukkitRunnable() {
                           @Override
                           public void run() {
                              if (placeLoc.getState() instanceof CreatureSpawner finalCS) {
                                 var pdcInner = bsm.getPersistentDataContainer();
                                 if (pdcInner.has(SPAWNER_TYPE_KEY, PersistentDataType.STRING)) {
                                    String typeName = pdcInner.get(SPAWNER_TYPE_KEY, PersistentDataType.STRING);
                                    if (typeName != null) finalCS.setSpawnedType(EntityType.valueOf(typeName));
                                    
                                    if (pdcInner.has(SPAWNER_DELAY_KEY, PersistentDataType.INTEGER)) 
                                       finalCS.setDelay(pdcInner.get(SPAWNER_DELAY_KEY, PersistentDataType.INTEGER));
                                    if (pdcInner.has(SPAWNER_MIN_DELAY_KEY, PersistentDataType.INTEGER))
                                       finalCS.setMinSpawnDelay(pdcInner.get(SPAWNER_MIN_DELAY_KEY, PersistentDataType.INTEGER));
                                    if (pdcInner.has(SPAWNER_MAX_DELAY_KEY, PersistentDataType.INTEGER))
                                       finalCS.setMaxSpawnDelay(pdcInner.get(SPAWNER_MAX_DELAY_KEY, PersistentDataType.INTEGER));
                                    
                                    finalCS.update(true, true);
                                 }
                              }
                           }
                        }.runTaskLater(this.plugin, 1L);
                     }

                     // 处理告示牌数据恢复
                     if (storedData instanceof Sign sSign && liveState instanceof Sign lSign) {
                        restoreSignSide(sSign.getSide(Side.FRONT), lSign.getSide(Side.FRONT));
                        restoreSignSide(sSign.getSide(Side.BACK), lSign.getSide(Side.BACK));
                        lSign.setWaxed(sSign.isWaxed());
                     }

                     if (storedData instanceof Container c1 && liveState instanceof Container c2) {
                        if (c2.getInventory() instanceof DoubleChestInventory dci) {
                           if (dci.getLeftSide().getHolder().equals(c2)) {
                              dci.getLeftSide().setContents(c1.getInventory().getContents());
                           } else {
                              dci.getRightSide().setContents(c1.getInventory().getContents());
                           }
                        } else {
                           c2.getInventory().setContents(c1.getInventory().getContents());
                        }
                     }
                     
                     // 更新状态，只有下界传送门不需要物理更新
                     liveState.update(true, mat != Material.NETHER_PORTAL);
                     this.logBlockPlace(player, placeLoc);
                     placementLogged = true;
                  }

                  if (!placementLogged) {
                     this.logBlockPlace(player, placeLoc);
                  }

                  carried.remove();
                  this.playConfigSound(player, "place");
               }

               this.carriedEntities.remove(player.getUniqueId());
               this.carriedBlockData.remove(player.getUniqueId());
            }
         } else {
            this.carriedEntities.remove(player.getUniqueId());
         }
      }
   }

   private void restoreStack(Entity root) {
      this.removeEntityFromCarryNoCollisionTeams(root);
      this.restoreGravityState(root);
      root.setFallDistance(0.0F);

      if (root instanceof LivingEntity) {
         ((LivingEntity)root).setAI(true);
         if (root instanceof Mob) {
            ((Mob)root).setAware(true);
         }

         ((LivingEntity)root).setCollidable(true);
         ((LivingEntity)root).setInvulnerable(false);
      }

      for (Entity pass : root.getPassengers()) {
         this.restoreStack(pass);
      }
   }

   private void captureGravityState(Entity entity) {
      this.carriedEntityGravityStates.putIfAbsent(entity.getUniqueId(), entity.hasGravity());
   }

   private void restoreGravityState(Entity entity) {
      Boolean hadGravity = this.carriedEntityGravityStates.remove(entity.getUniqueId());
      if (hadGravity != null) {
         entity.setGravity(hadGravity);
      }
   }

   private int getStackDepth(Entity entity) {
      int depth = 1;
      Entity current = entity;
      while (!current.getPassengers().isEmpty()) {
         current = current.getPassengers().get(0);
         depth++;
      }
      return depth;
   }

   private void removeEntityStack(Entity root) {
      List<Entity> stack = new java.util.ArrayList<>();
      this.collectEntityStack(root, stack);

      for (Entity entity : stack) {
         for (Entity passenger : new java.util.ArrayList<>(entity.getPassengers())) {
            entity.removePassenger(passenger);
         }

         if (entity.getVehicle() != null) {
            entity.leaveVehicle();
         }
      }

      for (int i = stack.size() - 1; i >= 0; i--) {
         Entity entity = stack.get(i);
         this.removeEntityFromCarryNoCollisionTeams(entity);
         this.carriedEntityGravityStates.remove(entity.getUniqueId());
         if (entity.isValid()) {
            entity.remove();
         }
      }
   }

   private void collectEntityStack(Entity root, List<Entity> stack) {
      if (root == null || stack.contains(root)) {
         return;
      }

      stack.add(root);
      for (Entity passenger : new java.util.ArrayList<>(root.getPassengers())) {
         this.collectEntityStack(passenger, stack);
      }
   }

   private void teleportStack(Entity root, Location loc) {
      // 获取当前所有的乘客
      List<Entity> passengers = new java.util.ArrayList<>(root.getPassengers());
      // 移除所有乘客，以便能传送底层实体
      for (Entity p : passengers) {
         root.removePassenger(p);
      }
      
      // 传送底层实体
      root.teleport(loc);
      
      // 重新添加乘客，并递归处理
      for (Entity p : passengers) {
         root.addPassenger(p);
         // 注意：乘客不需要 teleport，因为 addPassenger 会自动把它们拉过去
         // 但我们需要确保递归检查乘客的乘客
      }
   }

   public void dropCarried(Player player) {
      if (this.isCarrying(player)) {
         Entity carried = this.carriedEntities.get(player.getUniqueId());
         this.stopRotationTask(player);
         if (carried != null) {
            player.removePassenger(carried);
            if (carried instanceof Player carriedPlayer) {
               this.restorePlayerCarryState(carriedPlayer);
               carriedPlayer.teleport(this.getPlayerReleaseLocation(player));
            } else if (carried instanceof LivingEntity mob) {
               this.restoreStack(mob);
            } else if (this.isCarriedBlockVisual(carried)) {
               if (carried.getPersistentDataContainer().has(this.ITEM_KEY, PersistentDataType.STRING)) {
                  String serialized = (String)carried.getPersistentDataContainer().get(this.ITEM_KEY, PersistentDataType.STRING);
                  ItemStack item = InventorySerializer.deserializeItem(serialized);
                  if (item != null) {
                     player.getWorld().dropItemNaturally(player.getLocation(), item);
                  }
               } else {
                  ItemStack data = this.carriedBlockData.get(player.getUniqueId());
                  if (data != null) {
                     player.getWorld().dropItemNaturally(player.getLocation(), data);
                  }
               }
               carried.remove();
            }
         }

         this.carriedEntities.remove(player.getUniqueId());
         this.carriedBlockData.remove(player.getUniqueId());
      }
   }

   private void startRotationTask(Player player, Entity carried) {
      this.stopRotationTask(player);
      this.updateCarriedPose(player, carried);
      if (!this.isCarriedBy(player, carried)) {
         return;
      }

      BukkitTask task = (new BukkitRunnable() {
         public void run() {
            Entity current = CarryManager.this.carriedEntities.get(player.getUniqueId());
            if (!player.isOnline()
               || current == null
               || !current.getUniqueId().equals(carried.getUniqueId())
               || !carried.isValid()
               || carried.isDead()) {
               CarryManager.this.stopRotationTask(player);
               this.cancel();
               return;
            }

            CarryManager.this.updateCarriedPose(player, carried);
         }
      }).runTaskTimer(this.plugin, 0L, 1L);
      this.rotationTasks.put(player.getUniqueId(), task);
   }

   private void updateCarriedPose(Player player, Entity carried) {
      this.updateCarriedPose(player, carried, player.getLocation());
   }

   private void updateCarriedPose(Player player, Entity carried, Location playerLocation) {
      if (carried instanceof BlockDisplay display
         && this.isCommandBlock(display.getBlock().getMaterial())
         && !player.isOp()) {
         this.clearCarry(player);
         this.sendMsg(player, "no-permission");
         return;
      }

      Location loc = this.getCarriedPoseLocation(player, carried, playerLocation);
      carried.setVelocity(new org.bukkit.util.Vector(0.0, 0.0, 0.0));
      carried.setFallDistance(0.0F);

      if (carried instanceof Player carriedPlayer) {
         if (!carriedPlayer.isOnline()) {
            this.releasePlayerCarry(player, carriedPlayer, player.getLocation());
            return;
         }

         carriedPlayer.setVelocity(new org.bukkit.util.Vector(0.0, 0.0, 0.0));
         this.teleportCarriedPlayer(carriedPlayer, loc);
      } else if (this.isCarriedBlockVisual(carried)) {
         carried.teleport(loc);
         carried.setRotation(loc.getYaw(), 0.0F);
      } else {
         carried.teleport(loc);
         carried.setRotation(loc.getYaw(), 0.0F);
      }
   }

   private Location getCarriedPoseLocation(Player player, Entity carried, Location playerLocation) {
      Location loc = playerLocation.clone();
      org.bukkit.util.Vector forward = this.getHorizontalForward(playerLocation);

      double forwardOffset = CARRIED_ENTITY_FORWARD_OFFSET;
      double heightOffset = CARRIED_ENTITY_CENTER_HEIGHT;

      if (carried instanceof Player) {
         forwardOffset = CARRIED_PLAYER_FORWARD_OFFSET;
         heightOffset = CARRIED_PLAYER_HEIGHT_OFFSET;
      } else if (this.isCarriedBlockVisual(carried)) {
         forwardOffset = CARRIED_BLOCK_FORWARD_OFFSET;
         heightOffset = CARRIED_BLOCK_HEIGHT_OFFSET;
      } else if (carried != null) {
         org.bukkit.util.BoundingBox box = carried.getBoundingBox();
         double width = Math.max(box.getWidthX(), box.getWidthZ());
         double height = box.getHeight();
         forwardOffset += Math.min(width, 1.4D) * 0.2D;
         heightOffset = Math.max(0.25D, CARRIED_ENTITY_CENTER_HEIGHT - Math.min(height, 1.6D) * 0.5D);
      }

      loc.add(forward.multiply(forwardOffset));
      loc.add(0.0D, heightOffset, 0.0D);
      loc.setYaw(playerLocation.getYaw());
      loc.setPitch(0.0F);
      return loc;
   }

   private org.bukkit.util.Vector getHorizontalForward(Location location) {
      org.bukkit.util.Vector forward = location.getDirection();
      forward.setY(0.0D);
      if (forward.lengthSquared() < 0.0001D) {
         double yaw = Math.toRadians(location.getYaw());
         forward.setX(-Math.sin(yaw));
         forward.setZ(Math.cos(yaw));
      }
      return forward.normalize();
   }

   private void teleportCarriedPlayer(Player carriedPlayer, Location location) {
      UUID playerId = carriedPlayer.getUniqueId();
      this.internalCarryTeleports.add(playerId);
      carriedPlayer.teleport(location);
      this.plugin.getServer().getScheduler().runTask(this.plugin, () -> this.internalCarryTeleports.remove(playerId));
   }

   public void clearCarry(Player player) {
      // 移除地图中的实体
      Entity carried = this.carriedEntities.remove(player.getUniqueId());
      if (carried != null) {
         player.removePassenger(carried);
         if (carried instanceof Player carriedPlayer) {
            this.restorePlayerCarryState(carriedPlayer);
            carriedPlayer.teleport(this.getPlayerReleaseLocation(player));
        } else {
            this.removeEntityStack(carried);
        }
      }

      // 强制清理：遍历所有乘客，防止地图数据不同步导致的残留
      for (Entity passenger : new java.util.ArrayList<>(player.getPassengers())) {
          if (passenger instanceof Player carriedPlayer) {
              if (player.getUniqueId().equals(this.carriedPlayers.get(carriedPlayer.getUniqueId()))) {
                  this.releasePlayerCarry(player, carriedPlayer, this.getPlayerReleaseLocation(player));
              }
              continue;
          }

          if (this.isCarriedBlockVisual(passenger) || passenger instanceof LivingEntity) {
              // 如果它没有 AI 或者是搬运方块显示实体，很可能是我们的搬运实体
              if (this.isCarriedBlockVisual(passenger) || (passenger instanceof LivingEntity && !((LivingEntity)passenger).hasAI())) {
                  player.removePassenger(passenger);
                  passenger.remove();
              }
          }
      }

      this.carriedBlockData.remove(player.getUniqueId());
      this.stopRotationTask(player);

      // 清除持久化数据
      player.getPersistentDataContainer().remove(this.CARRY_TYPE_KEY);
      player.getPersistentDataContainer().remove(this.CARRY_DATA_KEY);
   }

   // 修复：获取合法的物品材质，避免 OAK_WALL_SIGN 等报错
   private Material getItemMaterial(Material mat) {
        String name = mat.name();
        if (name.endsWith("_WALL_SIGN")) {
            return Material.valueOf(name.replace("_WALL_SIGN", "_SIGN"));
        }
        if (name.endsWith("_WALL_HANGING_SIGN")) {
            return Material.valueOf(name.replace("_WALL_HANGING_SIGN", "_HANGING_SIGN"));
        }
        
        // 特殊处理没有物品形态的方块，它们不能直接用于实例化 ItemStack
         if (!mat.isItem()) {
             // 针对已知无物品材质的方块，返回屏障作为载体
             // 实际方块材质会通过 PDC (last_carry_mat) 恢复
             return Material.BARRIER;
         }

       return mat;
   }

   private BlockData getCarriedVisualBlockData(Material mat, BlockData originalData) {
      BlockData visualData = isSignLike(mat) ? getItemMaterial(mat).createBlockData() : originalData.clone();
      this.normalizeCarriedVisualFacing(visualData);
      return visualData;
   }

   private Entity createCarriedBlockVisual(Location loc, Material mat, BlockData originalData) {
      if (this.shouldUseItemDisplayForCarriedBlock(mat)) {
         ItemDisplay display = (ItemDisplay)loc.getWorld().spawnEntity(loc, EntityType.ITEM_DISPLAY);
         display.addScoreboardTag(CARRIED_BLOCK_DISPLAY_TAG);
         display.setBillboard(Billboard.FIXED);
         display.setItemStack(new ItemStack(getItemMaterial(mat)));
         display.setItemDisplayTransform(ItemDisplay.ItemDisplayTransform.NONE);
         this.configureCarriedDisplay(display);
         this.applyCarriedItemVisualTransform(display);
         return display;
      }

      BlockDisplay display = (BlockDisplay)loc.getWorld().spawnEntity(loc, EntityType.BLOCK_DISPLAY);
      display.addScoreboardTag(CARRIED_BLOCK_DISPLAY_TAG);
      display.setBillboard(Billboard.FIXED);
      display.setBlock(this.getCarriedVisualBlockData(mat, originalData));
      this.configureCarriedDisplay(display);
      this.applyCarriedVisualTransform(display);
      return display;
   }

   private boolean shouldUseItemDisplayForCarriedBlock(Material mat) {
      return mat == Material.CHEST || mat == Material.TRAPPED_CHEST || mat == Material.ENDER_CHEST;
   }

   private void applyCarriedVisualTransform(org.bukkit.entity.Display display) {
      Transformation transform = display.getTransformation();
      transform.getTranslation().set(BLOCK_DISPLAY_OFFSET_X, BLOCK_DISPLAY_OFFSET_Y, BLOCK_DISPLAY_OFFSET_Z);
      transform.getLeftRotation().set(0.0F, 0.0F, 0.0F, 1.0F);
      transform.getScale().set(BLOCK_DISPLAY_SCALE);
      display.setTransformation(transform);
   }

   private void applyCarriedItemVisualTransform(org.bukkit.entity.Display display) {
      Transformation transform = display.getTransformation();
      transform.getTranslation().set(ITEM_DISPLAY_OFFSET_X, ITEM_DISPLAY_OFFSET_Y, ITEM_DISPLAY_OFFSET_Z);
      transform.getLeftRotation().set(0.0F, 0.8F, 0.0F, 0.0F);
      transform.getScale().set(ITEM_DISPLAY_SCALE);
      display.setTransformation(transform);
   }

   private void configureCarriedDisplay(org.bukkit.entity.Display display) {
      display.setTeleportDuration(this.getClampedConfigInt("carry-display.teleport-duration-ticks", 1, 0, 59));
      display.setInterpolationDelay(this.getClampedConfigInt("carry-display.interpolation-delay-ticks", 0, -1, 59));
      display.setInterpolationDuration(this.getClampedConfigInt("carry-display.interpolation-duration-ticks", 0, 0, 59));
   }

   private int getClampedConfigInt(String path, int defaultValue, int min, int max) {
      int value = this.plugin.getConfig().getInt(path, defaultValue);
      return Math.max(min, Math.min(max, value));
   }

   private void normalizeCarriedVisualFacing(BlockData visualData) {
      if (visualData instanceof org.bukkit.block.data.type.Chest chestData) {
         chestData.setType(Type.SINGLE);
      }

      if (visualData instanceof Directional directional) {
         if (directional.getFaces().contains(BlockFace.NORTH)) {
            directional.setFacing(BlockFace.NORTH);
         } else if (!directional.getFaces().isEmpty()) {
            directional.setFacing(directional.getFaces().iterator().next());
         }
      } else if (visualData instanceof Rotatable rotatable) {
         rotatable.setRotation(BlockFace.NORTH);
      } else if (visualData instanceof Orientable orientable) {
         if (orientable.getAxes().contains(Axis.Z)) {
            orientable.setAxis(Axis.Z);
         } else if (!orientable.getAxes().isEmpty()) {
            orientable.setAxis(orientable.getAxes().iterator().next());
         }
      }
   }

   private boolean isSignLike(Material mat) {
      String name = mat.name();
      return name.endsWith("_SIGN")
         || name.endsWith("_WALL_SIGN")
         || name.endsWith("_HANGING_SIGN")
         || name.endsWith("_WALL_HANGING_SIGN");
   }

   // 修复：判断玩家是否在看告示牌的背面
   private boolean isLookingAtBack(Player player, BlockData data) {
       BlockFace signFacing = null;
       if (data instanceof Rotatable rotatable) {
           signFacing = rotatable.getRotation(); // 地面告示牌的正面方向
       } else if (data instanceof Directional directional) {
           signFacing = directional.getFacing(); // 墙面告示牌的正面方向
       }

       if (signFacing == null) return false;

       // 玩家看向的方向向量
       Vector3f playerLook = player.getLocation().getDirection().toVector3f();
       // 告示牌正面的方向向量
       Vector3f faceVector = new Vector3f(signFacing.getModX(), signFacing.getModY(), signFacing.getModZ());
       
       // 如果两个向量的点积大于 0，说明方向基本一致（玩家从背面看，看向正面方向）
       // 或者更直观的：如果玩家视角和告示牌正面方向夹角小于 90 度，说明在看背面
       return playerLook.dot(faceVector) > 0;
   }

   private void stopRotationTask(Player player) {
      BukkitTask task = this.rotationTasks.remove(player.getUniqueId());
      if (task != null) {
         task.cancel();
      }
   }

   public void dropAllCarried() {
      for (UUID uuid : this.carriedEntities.keySet()) {
         Player player = this.plugin.getServer().getPlayer(uuid);
         if (player != null) {
            this.stopRotationTask(player);
         }

         Entity e = this.carriedEntities.get(uuid);
         if (e != null) {
            if (e.getVehicle() != null) {
               e.leaveVehicle();
            }

            if (e instanceof Player carriedPlayer && player != null) {
               player.removePassenger(carriedPlayer);
               this.restorePlayerCarryState(carriedPlayer);
               carriedPlayer.teleport(this.getPlayerReleaseLocation(player));
            } else if (e instanceof LivingEntity && !this.isCarriedBlockVisual(e)) {
               this.restoreStack(e);
            } else if (this.isCarriedBlockVisual(e)) {
               e.remove();
            }
         }
      }

      this.carriedEntities.clear();
      this.carriedBlockData.clear();
      this.carriedEntityGravityStates.clear();
   }

   private boolean isSameChestType(Material m1, Material m2) {
      return (m1 == Material.CHEST && m2 == Material.CHEST) || (m1 == Material.TRAPPED_CHEST && m2 == Material.TRAPPED_CHEST);
   }

   private boolean tryMergeChest(Block placeLoc, Block target, org.bukkit.block.data.type.Chest chestData, Type thisType, Type targetType) {
      if (isSameChestType(placeLoc.getType(), target.getType())) {
          BlockData targetData = target.getBlockData();
          if (targetData instanceof org.bukkit.block.data.type.Chest targetChest && 
              targetChest.getFacing() == chestData.getFacing() && 
              targetChest.getType() == Type.SINGLE) {
              
              chestData.setType(thisType);
              targetChest.setType(targetType);
              target.setBlockData(targetChest);
              return true;
          }
      }
      return false;
   }

   private boolean isCommandBlock(Material material) {
      return material == Material.COMMAND_BLOCK || material == Material.CHAIN_COMMAND_BLOCK || material == Material.REPEATING_COMMAND_BLOCK;
   }

   private void restoreSignSide(org.bukkit.block.sign.SignSide source, org.bukkit.block.sign.SignSide target) {
      for (int i = 0; i < 4; i++) {
         target.line(i, source.line(i));
      }
      target.setColor(source.getColor());
      target.setGlowingText(source.isGlowingText());
   }

   private BlockFace getLeftFace(BlockFace facing) {
      switch (facing) {
         case NORTH: return BlockFace.WEST;
         case SOUTH: return BlockFace.EAST;
         case EAST: return BlockFace.NORTH;
         case WEST: return BlockFace.SOUTH;
         default: return BlockFace.NORTH;
      }
   }

   private BlockFace getRightFace(BlockFace facing) {
      switch (facing) {
         case NORTH: return BlockFace.EAST;
         case SOUTH: return BlockFace.WEST;
         case EAST: return BlockFace.SOUTH;
         case WEST: return BlockFace.NORTH;
         default: return BlockFace.NORTH;
      }
   }

   private void writeEntityData(ConfigurationSection section, Entity entity) {
      section.set("type", entity.getType().name());
      section.set("uuid", entity.getUniqueId().toString());

      if (entity.getCustomName() != null) {
         section.set("name", entity.getCustomName());
         section.set("name_visible", entity.isCustomNameVisible());
      }

      if (entity instanceof Tameable tameable) {
         if (tameable.getOwnerUniqueId() != null) {
            section.set("owner_uuid", tameable.getOwnerUniqueId().toString());
         }
         section.set("tamed", tameable.isTamed());
      }

      if (entity instanceof Sittable sittable) {
         section.set("sitting", sittable.isSitting());
      }

      if (entity instanceof Wolf wolf) {
         section.set("wolf_angry", wolf.isAngry());
         if (wolf.getCollarColor() != null) {
            section.set("wolf_collar", wolf.getCollarColor().name());
         }
      }

      if (entity instanceof Ageable ageable) {
         section.set("age", ageable.getAge());
         section.set("age_lock", ageable.getAgeLock());
      }

      if (entity instanceof Villager villager) {
         section.set("villager_profession", villager.getProfession().name());
         section.set("villager_type", villager.getVillagerType().name());
         section.set("villager_level", villager.getVillagerLevel());
         section.set("villager_experience", villager.getVillagerExperience());
      }

      if (entity instanceof Colorable colorable) {
         section.set("color", colorable.getColor().name());
      }

      if (entity instanceof LivingEntity living) {
         section.set("health", living.getHealth());
         section.set("absorption", living.getAbsorptionAmount());

         EntityEquipment equip = living.getEquipment();
         if (equip != null) {
            section.set("equip_main", equip.getItemInMainHand());
            section.set("equip_off", equip.getItemInOffHand());
            section.set("equip_helmet", equip.getHelmet());
            section.set("equip_chest", equip.getChestplate());
            section.set("equip_legs", equip.getLeggings());
            section.set("equip_boots", equip.getBoots());
         }
      }

      if (entity instanceof AbstractHorse horse) {
         section.set("domestication", horse.getDomestication());
         section.set("max_domestication", horse.getMaxDomestication());
         section.set("jump_strength", horse.getJumpStrength());
         if (horse.getInventory() != null) {
            section.set("horse_saddle", horse.getInventory().getSaddle());
            if (horse.getInventory() instanceof ArmoredHorseInventory armored) {
               section.set("horse_armor", armored.getArmor());
            }
            if (horse.getInventory() instanceof LlamaInventory llamaInv) {
               section.set("llama_decor", llamaInv.getDecor());
            }
         }
      }

      if (entity instanceof ChestedHorse chested) {
         section.set("has_chest", chested.isCarryingChest());
         if (chested.isCarryingChest()) {
            section.set("chest_items", chested.getInventory().getContents());
         }
      }

      ConfigurationSection passengersSection = section.createSection("passengers");
      int index = 0;
      for (Entity passenger : entity.getPassengers()) {
         ConfigurationSection child = passengersSection.createSection(String.valueOf(index++));
         this.writeEntityData(child, passenger);
      }
   }

   private Entity createEntityTree(ConfigurationSection section, Location location) {
      String typeName = section.getString("type");
      if (typeName == null) {
         return null;
      }

      EntityType entityType = EntityType.valueOf(typeName);
      Entity entity = location.getWorld().spawnEntity(location, entityType);

      if (section.contains("name")) {
         entity.setCustomName(section.getString("name"));
         entity.setCustomNameVisible(section.getBoolean("name_visible"));
      }

      if (entity instanceof Tameable tameable) {
         if (section.contains("owner_uuid")) {
            tameable.setOwner(this.plugin.getServer().getOfflinePlayer(UUID.fromString(section.getString("owner_uuid"))));
         }
         tameable.setTamed(section.getBoolean("tamed"));
      }

      if (entity instanceof Sittable sittable && section.contains("sitting")) {
         sittable.setSitting(section.getBoolean("sitting"));
      }

      if (entity instanceof Wolf wolf) {
         if (section.contains("wolf_collar")) {
            wolf.setCollarColor(DyeColor.valueOf(section.getString("wolf_collar")));
         }
         if (section.contains("wolf_angry")) {
            wolf.setAngry(section.getBoolean("wolf_angry"));
         }
      }

      if (entity instanceof Ageable ageable) {
         ageable.setAge(section.getInt("age"));
         ageable.setAgeLock(section.getBoolean("age_lock"));
      }

      if (entity instanceof Villager villager) {
         if (section.contains("villager_profession")) {
            villager.setProfession(Villager.Profession.valueOf(section.getString("villager_profession")));
         }
         if (section.contains("villager_type")) {
            villager.setVillagerType(Villager.Type.valueOf(section.getString("villager_type")));
         }
         if (section.contains("villager_level")) {
            villager.setVillagerLevel(section.getInt("villager_level"));
         }
         if (section.contains("villager_experience")) {
            villager.setVillagerExperience(section.getInt("villager_experience"));
         }
      }

      if (entity instanceof Colorable colorable && section.contains("color")) {
         colorable.setColor(DyeColor.valueOf(section.getString("color")));
      }

      if (entity instanceof LivingEntity living) {
         if (section.contains("health")) living.setHealth(section.getDouble("health"));
         if (section.contains("absorption")) living.setAbsorptionAmount(section.getDouble("absorption"));

         EntityEquipment equip = living.getEquipment();
         if (equip != null) {
            if (section.contains("equip_main")) equip.setItemInMainHand(section.getItemStack("equip_main"));
            if (section.contains("equip_off")) equip.setItemInOffHand(section.getItemStack("equip_off"));
            if (section.contains("equip_helmet")) equip.setHelmet(section.getItemStack("equip_helmet"));
            if (section.contains("equip_chest")) equip.setChestplate(section.getItemStack("equip_chest"));
            if (section.contains("equip_legs")) equip.setLeggings(section.getItemStack("equip_legs"));
            if (section.contains("equip_boots")) equip.setBoots(section.getItemStack("equip_boots"));
         }
      }

      if (entity instanceof AbstractHorse horse) {
         horse.setDomestication(section.getInt("domestication"));
         horse.setMaxDomestication(section.getInt("max_domestication"));
         horse.setJumpStrength(section.getDouble("jump_strength"));
         if (horse.getInventory() != null) {
            horse.getInventory().setSaddle(section.getItemStack("horse_saddle"));
            if (horse.getInventory() instanceof ArmoredHorseInventory armored) {
               armored.setArmor(section.getItemStack("horse_armor"));
            }
            if (horse.getInventory() instanceof LlamaInventory llamaInv) {
               llamaInv.setDecor(section.getItemStack("llama_decor"));
            }
         }
      }

      if (entity instanceof ChestedHorse chested && section.getBoolean("has_chest")) {
         chested.setCarryingChest(true);
         Object items = section.get("chest_items");
         if (items instanceof List) {
            List<?> itemList = (List<?>) items;
            ItemStack[] contents = new ItemStack[itemList.size()];
            for (int i = 0; i < itemList.size(); i++) {
               if (itemList.get(i) instanceof ItemStack) {
                  contents[i] = (ItemStack) itemList.get(i);
               }
            }
            chested.getInventory().setContents(contents);
         }
      }

      ConfigurationSection passengersSection = section.getConfigurationSection("passengers");
      if (passengersSection != null) {
         for (String key : passengersSection.getKeys(false).stream().sorted(Comparator.comparingInt(Integer::parseInt)).toList()) {
            Entity passenger = this.createEntityTree(passengersSection.getConfigurationSection(key), location);
            if (passenger != null) {
               entity.addPassenger(passenger);
            }
         }
      }

      return entity;
   }

   public void saveCarry(Player player) {
      if (this.isCarrying(player)) {
         Entity carried = this.carriedEntities.get(player.getUniqueId());
         ItemStack data = this.carriedBlockData.get(player.getUniqueId());
         if (carried != null && carried.isValid()) {
            this.stopRotationTask(player);
            // 实体搬运
            if (carried instanceof Player carriedPlayer) {
               this.releasePlayerCarry(player, carriedPlayer, this.getPlayerReleaseLocation(player));
            } else if (!this.isCarriedBlockVisual(carried)) {
               this.saveEntityToPDC(player, carried);
               this.removeEntityStack(carried);
            } 
            // 方块搬运
            else if (data != null) {
               this.saveBlockToPDC(player, data);
               carried.remove();
            }
         }
         this.carriedEntities.remove(player.getUniqueId());
         this.carriedBlockData.remove(player.getUniqueId());
      }
   }

   public void handleTeleport(Player player, Location from, Location to) {
      if (this.internalCarryTeleports.remove(player.getUniqueId())) {
         return;
      }

      Player carrier = this.getCarrierOfPlayer(player);
      if (carrier != null) {
         Location releaseLocation = to != null ? to.clone().add(0.0, 0.2, 0.0) : this.getPlayerReleaseLocation(carrier);
         this.releasePlayerCarry(carrier, player, releaseLocation);
      }

      if (this.isCarrying(player)) {
         Entity carried = this.carriedEntities.get(player.getUniqueId());
         ItemStack data = this.carriedBlockData.get(player.getUniqueId());
          
          if (carried != null && carried.isValid()) {
             this.stopRotationTask(player);

             if (carried instanceof Player carriedPlayer) {
                Location releaseLocation = to != null ? to.clone().add(0.0, 0.2, 0.0) : this.getPlayerReleaseLocation(player);
                this.releasePlayerCarry(player, carriedPlayer, releaseLocation);
                return;
             }
             
             // 无论是跨维度还是同维度长距离传送，旧实体都可能因为区块卸载或同步问题脱离
             // 我们统一采用“保存-删除-重建”策略，以确保搬运状态绝对同步
             if (!this.isCarriedBlockVisual(carried)) {
                if (to != null && from != null && from.getWorld() != null && from.getWorld().equals(to.getWorld())) {
                  player.removePassenger(carried);
                  this.teleportStack(carried, this.getCarriedPoseLocation(player, carried, to));
                  this.startRotationTask(player, carried);
                  return;
                }

                this.saveEntityToPDC(player, carried);
                this.removeEntityStack(carried);
            } else if (data != null) {
               // 方块搬运：保存数据并在新位置重建显示实体
               this.saveBlockToPDC(player, data);
               carried.remove();
            }
         }

         this.carriedEntities.remove(player.getUniqueId());
         this.carriedBlockData.remove(player.getUniqueId());

         // 在新位置延迟重建
         new BukkitRunnable() {
            @Override
            public void run() {
               if (player.isOnline()) {
                  restoreCarry(player);
               }
            }
         }.runTaskLater(this.plugin, 5L); // 延迟 5 刻等待传送完成
      }
   }

   private void saveEntityToPDC(Player player, Entity entity) {
      player.getPersistentDataContainer().set(this.CARRY_TYPE_KEY, PersistentDataType.STRING, "ENTITY");

      YamlConfiguration config = new YamlConfiguration();
      this.writeEntityData(config.createSection("root"), entity);

      player.getPersistentDataContainer().set(this.CARRY_DATA_KEY, PersistentDataType.STRING, config.saveToString());
   }

   private void saveBlockToPDC(Player player, ItemStack data) {
      if (data.getItemMeta() instanceof BlockStateMeta bsm) {
          // 记录方块的原始材质，防止因无物品材质导致的反序列化失败
          String matName = bsm.getBlockState().getType().name();
          bsm.getPersistentDataContainer().set(new NamespacedKey(this.plugin, "original_material"), PersistentDataType.STRING, matName);
          data.setItemMeta(bsm);
          
          // 额外在玩家自身的 PDC 中也存一份备份，防止 ItemStack 序列化/反序列化彻底损坏数据
          player.getPersistentDataContainer().set(new NamespacedKey(this.plugin, "last_carry_mat"), PersistentDataType.STRING, matName);
      } else {
          // 核心修复：如果 ItemStack 没有 BlockStateMeta（如末地传送门占位符），
          // 尝试从物品本身的材质获取，前提是它是一个有效的方块材质且不是空气/屏障
          Material mat = data.getType();
          if (mat != Material.AIR && mat != Material.BARRIER && mat.isBlock()) {
              player.getPersistentDataContainer().set(new NamespacedKey(this.plugin, "last_carry_mat"), PersistentDataType.STRING, mat.name());
          }
      }
      String serialized = InventorySerializer.serializeItem(data);
      player.getPersistentDataContainer().set(this.CARRY_TYPE_KEY, PersistentDataType.STRING, "BLOCK");
      player.getPersistentDataContainer().set(this.CARRY_DATA_KEY, PersistentDataType.STRING, serialized);
   }

   public void restoreCarry(Player player) {
      if (player.getPersistentDataContainer().has(this.CARRY_TYPE_KEY, PersistentDataType.STRING)) {
         String type = (String)player.getPersistentDataContainer().get(this.CARRY_TYPE_KEY, PersistentDataType.STRING);
         String data = (String)player.getPersistentDataContainer().get(this.CARRY_DATA_KEY, PersistentDataType.STRING);
         if (type != null && data != null) {
            boolean success = false;
            if (type.equals("BLOCK")) {
               ItemStack item = InventorySerializer.deserializeItem(data);
               
               // 优先从玩家自身的 PDC 备份中恢复原始材质
               Material originalMat = null;
               NamespacedKey matKey = new NamespacedKey(this.plugin, "last_carry_mat");
               if (player.getPersistentDataContainer().has(matKey, PersistentDataType.STRING)) {
                   String matName = player.getPersistentDataContainer().get(matKey, PersistentDataType.STRING);
                   if (matName != null) {
                       try {
                           originalMat = Material.valueOf(matName);
                       } catch (Exception ignored) {}
                   }
               }

               // 如果玩家 PDC 没拿到，再尝试从物品元数据拿
               if (originalMat == null && item != null && item.getItemMeta() instanceof BlockStateMeta bsm) {
                   String matName = bsm.getPersistentDataContainer().get(new NamespacedKey(this.plugin, "original_material"), PersistentDataType.STRING);
                   if (matName != null) {
                       try {
                           originalMat = Material.valueOf(matName);
                       } catch (Exception ignored) {}
                   }
               }

               if (item != null || originalMat != null) {
                  // 针对传送门等无物品材质的方块，反序列化后 item 材质可能是 AIR 或 BARRIER
                  // 我们必须优先使用记录的原始方块材质
                  Material visualMat = (originalMat != null) ? originalMat : (item != null ? item.getType() : Material.AIR);
                  
                  if (visualMat != Material.AIR) {
                      Location loc = player.getLocation();
                      
                      BlockData blockData = null;
                      if (item != null && item.getItemMeta() instanceof BlockStateMeta bsm) {
                          blockData = bsm.getBlockState().getBlockData();
                      }
                      
                      if (blockData == null || blockData.getMaterial() == Material.AIR) {
                          blockData = visualMat.createBlockData();
                      }

                      Entity display = this.createCarriedBlockVisual(loc, visualMat, blockData);
                      this.carriedEntities.put(player.getUniqueId(), display);
                      this.startRotationTask(player, display);
                      
                      // 如果反序列化失败或材质不匹配，创建一个基于视觉材质的临时 ItemStack 占位
                      if (item == null || (visualMat != Material.AIR && (item.getType() == Material.AIR || item.getType() == Material.BARRIER))) {
                          // 核心修复：确保实例化 ItemStack 时使用的材质必须是有效的 Item 材质
                          Material itemMat = getItemMaterial(visualMat);
                          item = new ItemStack(itemMat);
                      }
                      this.carriedBlockData.put(player.getUniqueId(), item);
                      success = true;
                  }
               }
            } else if (type.equals("ENTITY")) {
               YamlConfiguration config = new YamlConfiguration();
               try {
                  config.loadFromString(data);
                  ConfigurationSection rootSection = config.getConfigurationSection("root");
                  if (rootSection != null) {
                     Entity entity = this.createEntityTree(rootSection, player.getLocation());
                     if (entity != null) {
                        this.processData(entity);
                        this.carriedEntities.put(player.getUniqueId(), entity);
                        this.startRotationTask(player, entity);
                        success = true;
                     }
                  }
               } catch (Exception e) {
                  this.plugin.getLogger().warning("Failed to restore entity: " + e.getMessage());
               }
            }

            if (success) {
               player.getPersistentDataContainer().remove(this.CARRY_TYPE_KEY);
               player.getPersistentDataContainer().remove(this.CARRY_DATA_KEY);
            } else {
               this.plugin.getLogger().warning("Failed to restore carry data for player " + player.getName() + ", PDC backup preserved.");
            }
            // 核心修复：不要在这里移除 last_carry_mat，它应该一直保留到方块真正放下的那一刻
            // player.getPersistentDataContainer().remove(new NamespacedKey(this.plugin, "last_carry_mat"));
         }
      }
   }

   public void saveAllCarried() {
      for (Player player : this.plugin.getServer().getOnlinePlayers()) {
         this.saveCarry(player);
      }
   }
}
