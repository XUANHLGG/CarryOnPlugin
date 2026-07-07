package com.tendoarisu.carryon;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.inventory.ItemStack;

public class InventorySerializer {
   public static String toBase64(ItemStack[] items) {
      YamlConfiguration config = new YamlConfiguration();
      config.set("i", Arrays.asList(items));
      return config.saveToString();
   }

   public static ItemStack[] fromBase64(String data) {
      YamlConfiguration config = new YamlConfiguration();

      try {
         config.loadFromString(data);
         List<?> list = config.getList("i");
         if (list == null) {
            return new ItemStack[0];
         } else {
            List<ItemStack> stacks = new ArrayList<>();

            for (Object o : list) {
               if (o instanceof ItemStack) {
                  stacks.add((ItemStack)o);
               } else {
                  stacks.add(null);
               }
            }

            return stacks.toArray(new ItemStack[0]);
         }
      } catch (Exception var6) {
         var6.printStackTrace();
         return new ItemStack[0];
      }
   }

   public static String serializeItem(ItemStack item) {
      YamlConfiguration config = new YamlConfiguration();
      config.set("item", item);
      return config.saveToString();
   }

   public static ItemStack deserializeItem(String data) {
      YamlConfiguration config = new YamlConfiguration();

      try {
         config.loadFromString(data);
         return config.getItemStack("item");
      } catch (Exception var3) {
         var3.printStackTrace();
         return null;
      }
   }
}
