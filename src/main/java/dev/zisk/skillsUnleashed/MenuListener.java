package dev.zisk.skillsUnleashed;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class MenuListener implements Listener {

    private final SkillsUnleashed plugin;

    public MenuListener(SkillsUnleashed plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onMenuClick(InventoryClickEvent event) {
        Player player = (Player) event.getWhoClicked();

        ItemStack item = event.getCurrentItem();
        if (item == null || !item.hasItemMeta()) return;

        PlayerProfile profile = plugin.getPlayerProfiles().computeIfAbsent(player.getUniqueId(), k -> new PlayerProfile());
        if(event.getView().getTitle().contains("Skills Menu") ||
                (event.getView().getTitle().contains("Foraging Levels") ||
                        (event.getView().getTitle().contains("Mining Levels") ||
                                (event.getView().getTitle().contains("Combat Levels"))))){

            event.setCancelled(true);


            Material type = event.getCurrentItem().getType();
            String title = event.getView().getTitle();
            String name = item.getItemMeta().getDisplayName();

            if(type == Material.IRON_PICKAXE){
                SkillsMenu.miningLevelsMenu(player, profile, event, 1);
            }
            if(type == Material.IRON_AXE){
                SkillsMenu.foragingLevelsMenu(player, profile, event, 1);
            }
            if(type == Material.IRON_SWORD){
                SkillsMenu.combatLevels(player, profile, event);
            }
            if(type == Material.FISHING_ROD){
                SkillsMenu.fishingLevels(player, profile, event);
            }

            if(title.contains("Mining Levels")){
                event.setCancelled(true);

                int currentPage = 1;
                try{
                    currentPage = Integer.parseInt(title.split("Page ")[1]);
                } catch(Exception e){

                }

                if (item.getType() == Material.PAPER && name.contains("Next")){
                    SkillsMenu.miningLevelsMenu(player, profile, event, currentPage + 1);
                }

                if(item.getType() == Material.PAPER && name.contains("Previous")){
                    if(currentPage > 1){
                        SkillsMenu.miningLevelsMenu(player, profile, event, currentPage - 1);
                    } else {
                        player.sendMessage(ChatColor.RED + "You are already on the first page!");
                    }

                }
            }

            if(title.contains("Foraging Levels")){
                event.setCancelled(true);

                int foragingCurrentPage = 1;
                try{
                    foragingCurrentPage = Integer.parseInt(title.split("Page ")[1]);
                } catch(Exception e){

                }

                if (item.getType() == Material.PAPER && name.contains("Next")){
                    SkillsMenu.foragingLevelsMenu(player, profile, event, foragingCurrentPage + 1);
                }

                if(item.getType() == Material.PAPER && name.contains("Previous")){
                    if(foragingCurrentPage > 1){
                        SkillsMenu.foragingLevelsMenu(player, profile, event, foragingCurrentPage - 1);
                    } else {
                        player.sendMessage(ChatColor.RED + "You are already on the first page!");
                    }

                }
            }

        }
    }
}
