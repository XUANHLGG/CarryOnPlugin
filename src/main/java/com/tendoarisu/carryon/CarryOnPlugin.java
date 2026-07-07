package com.tendoarisu.carryon;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CarryOnPlugin extends JavaPlugin implements TabCompleter {
   private static CarryOnPlugin instance;
   private CarryManager carryManager;
   private PlayerLeashVisualManager playerLeashVisualManager;

   public void onEnable() {
      instance = this;
      this.saveDefaultConfig();
      this.carryManager = new CarryManager(this);
      this.playerLeashVisualManager = new PlayerLeashVisualManager(this);
      this.getServer().getPluginManager().registerEvents(new CarryListener(this), this);
      this.playerLeashVisualManager.removeStaleManagedEntities();
      
      var cmd = this.getCommand("carryon");
      if (cmd != null) {
         cmd.setTabCompleter(this);
      }
      
      this.getLogger().info("CarryOn enabled!");
   }

   public void onDisable() {
      if (this.carryManager != null) {
         this.carryManager.saveAllCarried();
         this.carryManager.shutdownPlayerLeashes();
      }

      if (this.playerLeashVisualManager != null) {
         this.playerLeashVisualManager.shutdown();
      }

      this.getLogger().info("CarryOn disabled!");
   }

   public static CarryOnPlugin getInstance() {
      return instance;
   }

   public CarryManager getCarryManager() {
      return this.carryManager;
   }

   public PlayerLeashVisualManager getPlayerLeashVisualManager() {
      return this.playerLeashVisualManager;
   }

   public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
      if (!command.getName().equalsIgnoreCase("carryon") || args.length <= 0) {
         return false;
      }

      String subCommand = args[0].toLowerCase();
      if (subCommand.equals("reload")) {
         if (!sender.hasPermission("carryon.reload")) {
            if (sender instanceof Player player) {
               this.carryManager.sendMsg(player, "no-permission");
            } else {
               sender.sendMessage(ChatColor.translateAlternateColorCodes('&', this.getConfig().getString("messages.no-permission", "&cNo permission.")));
            }
            return true;
         }
         this.reloadConfig();
         if (sender instanceof Player player) {
            this.carryManager.sendMsg(player, "reload-success");
         } else {
            sender.sendMessage(ChatColor.translateAlternateColorCodes('&', this.getConfig().getString("messages.reload-success", "&aConfig reloaded.")));
         }
         return true;
      }

      if (subCommand.equals("clear")) {
         if (!sender.hasPermission("carryon.admin")) {
            if (sender instanceof Player player) {
               this.carryManager.sendMsg(player, "no-permission");
            } else {
               sender.sendMessage(ChatColor.translateAlternateColorCodes('&', this.getConfig().getString("messages.no-permission", "&cNo permission.")));
            }
            return true;
         }

         Player target;
           if (args.length > 1) {
              target = this.getServer().getPlayer(args[1]);
              if (target == null) {
                 if (sender instanceof Player player) {
                    this.carryManager.sendMsg(player, "player-not-found", "{player}", args[1]);
                 } else {
                    sender.sendMessage(ChatColor.RED + "未找到玩家: " + args[1]);
                 }
                 return true;
              }
           } else {
              if (!(sender instanceof Player)) {
                 sender.sendMessage(ChatColor.RED + "请指定一个玩家: /carryon clear <玩家>");
                 return true;
              }
              target = (Player)sender;
           }

           this.carryManager.clearCarry(target);
           if (sender instanceof Player player) {
              this.carryManager.sendMsg(player, "clear-success", "{player}", target.getName());
           } else {
              sender.sendMessage(ChatColor.GREEN + "已清除玩家 " + target.getName() + " 的搬运状态。");
           }
           return true;
      }

      return false;
   }

   @Override
   public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String alias, @NotNull String[] args) {
      if (!command.getName().equalsIgnoreCase("carryon")) {
         return null;
      }

      if (args.length == 1) {
         List<String> subCommands = new ArrayList<>();
         if (sender.hasPermission("carryon.reload")) subCommands.add("reload");
         if (sender.hasPermission("carryon.admin")) subCommands.add("clear");
         
         String current = args[0].toLowerCase();
         return subCommands.stream()
               .filter(s -> s.startsWith(current))
               .collect(Collectors.toList());
      }

      if (args.length == 2 && args[0].equalsIgnoreCase("clear")) {
         if (sender.hasPermission("carryon.admin")) {
            return null; // 返回 null 默认补全在线玩家
         }
      }

      return new ArrayList<>(); // 其他情况（包括 reload 后面）不返回补全
   }
}
