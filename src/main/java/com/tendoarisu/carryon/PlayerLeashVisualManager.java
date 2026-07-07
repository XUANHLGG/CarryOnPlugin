package com.tendoarisu.carryon;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.ProtocolManager;
import com.comphenix.protocol.events.PacketContainer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LeashHitch;
import org.bukkit.entity.Player;
import org.bukkit.entity.Rabbit;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;
import org.bukkit.util.Vector;

public class PlayerLeashVisualManager {
   public static final String PROXY_TAG = "carryon_player_leash_proxy";
   private static final String PROXY_TEAM_NAME = "carryon_nc";
   private static final int VIEW_DISTANCE_SQUARED = 96 * 96;
   private static final double PROXY_RECREATE_DISTANCE_SQUARED = 0.64;
   private static final double PLAYER_NECK_OFFSET_BELOW_EYE = 0.35;

   private static class VisualProxy {
      private final UUID targetId;
      private UUID holderId;
      private Location fenceAnchor;
      private Rabbit proxy;
      private LeashHitch hitch;

      private VisualProxy(UUID targetId) {
         this.targetId = targetId;
      }
   }

   private final CarryOnPlugin plugin;
   private final boolean protocolLibAvailable;
   private final ProtocolManager protocolManager;
   private final Map<UUID, VisualProxy> visualProxies = new HashMap<>();
   private BukkitTask tickTask;

   public PlayerLeashVisualManager(CarryOnPlugin plugin) {
      this.plugin = plugin;
      this.protocolLibAvailable = plugin.getServer().getPluginManager().getPlugin("ProtocolLib") != null;
      this.protocolManager = this.protocolLibAvailable ? ProtocolLibrary.getProtocolManager() : null;

      if (this.protocolLibAvailable) {
         this.plugin.getLogger().info("ProtocolLib detected, player leash visuals will use no-collision proxy links.");
         this.startTask();
      } else {
         this.plugin.getLogger().info("ProtocolLib not found, player leash visuals are disabled.");
      }
   }

   private void startTask() {
      this.tickTask = (new BukkitRunnable() {
         @Override
         public void run() {
            PlayerLeashVisualManager.this.tick();
         }
      }).runTaskTimer(this.plugin, 1L, 1L);
   }

   public boolean isProtocolLibAvailable() {
      return this.protocolLibAvailable;
   }

   public static boolean isManagedProxy(Entity entity) {
      return entity != null && entity.getScoreboardTags().contains(PROXY_TAG);
   }

   public void syncPlayerLeash(Player holder, Player target, Location fenceAnchor) {
      if (!this.protocolLibAvailable
         || !target.isOnline()
         || (fenceAnchor == null && (holder == null || !holder.isOnline()))) {
         return;
      }

      VisualProxy proxy = this.visualProxies.computeIfAbsent(target.getUniqueId(), VisualProxy::new);
      if (proxy.fenceAnchor != null
         && (fenceAnchor == null || !this.isSameAnchorBlock(proxy.fenceAnchor, fenceAnchor))) {
         this.removeHitch(proxy);
      }

      proxy.holderId = holder == null ? null : holder.getUniqueId();
      proxy.fenceAnchor = fenceAnchor == null ? null : fenceAnchor.clone();

      if (proxy.proxy == null || !proxy.proxy.isValid()) {
         proxy.proxy = this.createProxy(target);
      }

      this.updateProxy(proxy);
   }

   public void removePlayerLeash(UUID targetId) {
      VisualProxy proxy = this.visualProxies.remove(targetId);
      this.clearProxy(proxy);
   }

   private Rabbit createProxy(Player target) {
      Rabbit rabbit = (Rabbit)target.getWorld().spawnEntity(this.getProxyLocation(target), EntityType.RABBIT);
      rabbit.setBaby();
      rabbit.setAgeLock(true);
      rabbit.setSilent(true);
      rabbit.setInvisible(true);
      rabbit.setInvulnerable(true);
      rabbit.setCollidable(false);
      rabbit.setGravity(false);
      rabbit.setAI(false);
      rabbit.setAware(false);
      rabbit.setPersistent(false);
      rabbit.setRemoveWhenFarAway(false);
      rabbit.addScoreboardTag(PROXY_TAG);
      this.addProxyToNoCollisionTeams(rabbit);
      return rabbit;
   }

   private Rabbit recreateProxy(VisualProxy proxy, Player target) {
      if (proxy.proxy != null && proxy.proxy.isValid()) {
         this.removeProxyFromNoCollisionTeams(proxy.proxy);
         proxy.proxy.remove();
      }

      return this.createProxy(target);
   }

   private void addProxyToNoCollisionTeams(Entity entity) {
      this.addProxyToNoCollisionTeam(entity, this.getMainScoreboard());
      for (Player player : this.plugin.getServer().getOnlinePlayers()) {
         this.addProxyToNoCollisionTeam(entity, player.getScoreboard());
      }
   }

   private void addProxyToNoCollisionTeam(Entity entity, Scoreboard scoreboard) {
      Team team = this.getProxyNoCollisionTeam(scoreboard);
      if (team != null) {
         team.addEntry(entity.getUniqueId().toString());
      }
   }

   private void removeProxyFromNoCollisionTeams(Entity entity) {
      this.removeProxyFromNoCollisionTeam(entity, this.getMainScoreboard());
      for (Player player : this.plugin.getServer().getOnlinePlayers()) {
         this.removeProxyFromNoCollisionTeam(entity, player.getScoreboard());
      }
   }

   private void removeProxyFromNoCollisionTeam(Entity entity, Scoreboard scoreboard) {
      if (scoreboard == null) {
         return;
      }

      Team team = scoreboard.getTeam(PROXY_TEAM_NAME);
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

   private Team getProxyNoCollisionTeam(Scoreboard scoreboard) {
      if (scoreboard == null) {
         return null;
      }

      Team team = scoreboard.getTeam(PROXY_TEAM_NAME);
      if (team == null) {
         team = scoreboard.registerNewTeam(PROXY_TEAM_NAME);
      }

      team.setOption(Team.Option.COLLISION_RULE, Team.OptionStatus.NEVER);
      team.setCanSeeFriendlyInvisibles(false);
      return team;
   }

   private void updateProxy(VisualProxy proxy) {
      Player target = this.plugin.getServer().getPlayer(proxy.targetId);
      if (target == null || !target.isOnline() || proxy.proxy == null || !proxy.proxy.isValid()) {
         this.removePlayerLeash(proxy.targetId);
         return;
      }

      Location targetLoc = this.getProxyLocation(target);
      if (!proxy.proxy.getWorld().equals(targetLoc.getWorld())
         || proxy.proxy.getLocation().distanceSquared(targetLoc) > PROXY_RECREATE_DISTANCE_SQUARED) {
         proxy.proxy = this.recreateProxy(proxy, target);
      }

      proxy.proxy.setVelocity(new Vector(0.0, 0.0, 0.0));
      proxy.proxy.setFallDistance(0.0F);
      proxy.proxy.setSilent(true);
      proxy.proxy.setInvisible(true);
      proxy.proxy.setInvulnerable(true);
      proxy.proxy.setGravity(false);
      proxy.proxy.setAI(false);
      proxy.proxy.setAware(false);
      proxy.proxy.setCollidable(false);
      this.addProxyToNoCollisionTeams(proxy.proxy);
      proxy.proxy.teleport(targetLoc);

      int holderEntityId;
      Location visibilityAnchor = targetLoc;
      if (proxy.fenceAnchor != null) {
         if (proxy.fenceAnchor.getWorld() == null || !proxy.fenceAnchor.getWorld().equals(target.getWorld())) {
            this.removePlayerLeash(proxy.targetId);
            return;
         }

         proxy.hitch = this.ensureHitch(proxy.hitch, proxy.fenceAnchor);
         holderEntityId = proxy.hitch.getEntityId();
         visibilityAnchor = proxy.fenceAnchor;
      } else {
         this.removeHitch(proxy);
         Player holder = proxy.holderId == null ? null : this.plugin.getServer().getPlayer(proxy.holderId);
         if (holder == null || !holder.isOnline() || !holder.getWorld().equals(target.getWorld())) {
            this.removePlayerLeash(proxy.targetId);
            return;
         }
         holderEntityId = holder.getEntityId();
      }

      for (Player viewer : this.plugin.getServer().getOnlinePlayers()) {
         if (this.shouldViewerSee(viewer, targetLoc, visibilityAnchor)) {
            this.sendAttach(viewer, proxy.proxy.getEntityId(), holderEntityId);
         }
      }
   }

   private boolean shouldViewerSee(Player viewer, Location targetLoc, Location anchorLoc) {
      if (!viewer.isOnline() || targetLoc.getWorld() == null || !viewer.getWorld().equals(targetLoc.getWorld())) {
         return false;
      }

      Location viewerLoc = viewer.getLocation();
      return viewerLoc.distanceSquared(targetLoc) <= VIEW_DISTANCE_SQUARED
         || (anchorLoc != null
            && anchorLoc.getWorld() != null
            && viewer.getWorld().equals(anchorLoc.getWorld())
            && viewerLoc.distanceSquared(anchorLoc) <= VIEW_DISTANCE_SQUARED);
   }

   private Location getProxyLocation(Player target) {
      return target.getLocation().clone().add(0.0, Math.max(0.6, target.getEyeHeight() - PLAYER_NECK_OFFSET_BELOW_EYE), 0.0);
   }

   private boolean isSameAnchorBlock(Location first, Location second) {
      return first.getWorld() != null
         && second.getWorld() != null
         && first.getWorld().equals(second.getWorld())
         && first.getBlockX() == second.getBlockX()
         && first.getBlockY() == second.getBlockY()
         && first.getBlockZ() == second.getBlockZ();
   }

   private LeashHitch ensureHitch(LeashHitch existing, Location anchor) {
      if (existing != null && existing.isValid()) {
         if (!this.isSameAnchorBlock(existing.getLocation(), anchor)) {
            existing.remove();
         } else {
            existing.addScoreboardTag(PROXY_TAG);
            return existing;
         }
      }

      Location hitchLocation = anchor.getBlock().getLocation().add(0.5, 0.375, 0.5);
      LeashHitch hitch = (LeashHitch)anchor.getWorld().spawnEntity(hitchLocation, EntityType.LEASH_KNOT);
      hitch.addScoreboardTag(PROXY_TAG);
      return hitch;
   }

   private void removeHitch(VisualProxy proxy) {
      if (proxy.hitch != null && proxy.hitch.isValid()) {
         proxy.hitch.remove();
      }
      proxy.hitch = null;
   }

   private void clearProxy(VisualProxy proxy) {
      if (proxy == null) {
         return;
      }

      this.removeHitch(proxy);
      if (proxy.proxy != null && proxy.proxy.isValid()) {
         this.removeProxyFromNoCollisionTeams(proxy.proxy);
         proxy.proxy.remove();
      }
      proxy.proxy = null;
   }

   private void sendAttach(Player viewer, int entityId, int holderEntityId) {
      this.sendAttachPacket(viewer, entityId, holderEntityId);
   }

   private void sendAttachPacket(Player viewer, int firstEntityId, int secondEntityId) {
      PacketContainer packet = this.protocolManager.createPacket(PacketType.Play.Server.ATTACH_ENTITY);
      packet.getIntegers().writeSafely(0, firstEntityId);
      packet.getIntegers().writeSafely(1, secondEntityId);
      this.sendPacket(viewer, packet);
   }

   private void sendPacket(Player viewer, PacketContainer packet) {
      try {
         this.protocolManager.sendServerPacket(viewer, packet, false);
      } catch (RuntimeException e) {
         this.plugin.getLogger().warning("Failed to send player leash visual packet: " + e.getMessage());
      }
   }

   private void tick() {
      for (VisualProxy proxy : new ArrayList<>(this.visualProxies.values())) {
         this.updateProxy(proxy);
      }
   }

   public void removeStaleManagedEntities() {
      for (World world : this.plugin.getServer().getWorlds()) {
         for (Rabbit rabbit : world.getEntitiesByClass(Rabbit.class)) {
            if (isManagedProxy(rabbit)) {
               this.removeProxyFromNoCollisionTeams(rabbit);
               rabbit.remove();
            }
         }

         for (LeashHitch hitch : world.getEntitiesByClass(LeashHitch.class)) {
            if (isManagedProxy(hitch)) {
               hitch.remove();
            }
         }
      }
   }

   public void shutdown() {
      if (this.tickTask != null) {
         this.tickTask.cancel();
         this.tickTask = null;
      }

      for (VisualProxy proxy : new ArrayList<>(this.visualProxies.values())) {
         this.clearProxy(proxy);
      }
      this.visualProxies.clear();
   }
}
