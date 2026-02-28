package dev.zisk.skillsUnleashed;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;


public class SkillsMenu {

    public static void open(Player player, PlayerProfile profile) {

        Inventory baseMenu = Bukkit.createInventory(null, 36, "Skills Menu");

        ItemStack filler = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
        ItemMeta fillerMeta = filler.getItemMeta();
        if (fillerMeta != null) {
            fillerMeta.setDisplayName(" ");
            filler.setItemMeta(fillerMeta);
        }

        for (int i = 0; i < baseMenu.getSize(); i++) {
            baseMenu.setItem(i, filler);
        }

        //MINING SECTION
        ItemStack miningIcon = new ItemStack(Material.IRON_PICKAXE);
        ItemMeta miningMeta = miningIcon.getItemMeta();

        if (miningMeta != null) {
            miningMeta.setDisplayName("MINING SKILL");


            List<String> lore = new ArrayList<>();
            lore.add("LEVEL: " + profile.miningLevel);
            lore.add("XP: " + profile.miningXP + " / " + (profile.miningLevel * 100));
            lore.add("");
            lore.add("Click to view details");

            miningMeta.setLore(lore);
            miningIcon.setItemMeta(miningMeta);
            miningMeta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        }

        baseMenu.setItem(12, miningIcon);

        player.openInventory(baseMenu);


        // FORAGING SECTION
        ItemStack axeIcon = new ItemStack(Material.IRON_AXE);
        ItemMeta axeMeta = axeIcon.getItemMeta();

        if (axeMeta != null) {
            axeMeta.setDisplayName("FORAGING SKILL");

            List<String> lore = new ArrayList<>();
            lore.add("LEVEL: " + profile.foragingLevel);
            lore.add("XP: " + profile.foragingXP + " / " + (profile.foragingLevel * 100));
            lore.add("");
            lore.add("Click to view details");

            axeMeta.setLore(lore);
            axeIcon.setItemMeta(axeMeta);
            axeMeta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        }

        baseMenu.setItem(11, axeIcon);

        player.openInventory(baseMenu);

        // COMBAT SECTION
        ItemStack combatIcon = new ItemStack(Material.IRON_SWORD);
        ItemMeta combatMeta = combatIcon.getItemMeta();

        if (combatMeta != null) {
            combatMeta.setDisplayName("COMBAT SKILL");

            List<String> lore = new ArrayList<>();
            lore.add("LEVEL: " + profile.combatLevel);
            lore.add("XP: " + profile.combatXP + " / " + (profile.combatLevel * 100));
            lore.add("");
            lore.add("Click to view details");

            combatMeta.setLore(lore);
            combatIcon.setItemMeta(combatMeta);
            combatMeta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        }

        baseMenu.setItem(14, combatIcon);

        player.openInventory(baseMenu);

        // FISHING SECTION
        ItemStack fishingIcon = new ItemStack(Material.FISHING_ROD);
        ItemMeta fishingMeta = fishingIcon.getItemMeta();

        if (fishingMeta != null) {
            fishingMeta.setDisplayName("FISHING SKILL");

            List<String> lore = new ArrayList<>();
            lore.add("LEVEL: " + profile.fishingLevel);
            lore.add("XP: " + profile.fishingXP + " / " + (profile.fishingLevel * 100));
            lore.add("");
            lore.add("Click to view details");

            fishingMeta.setLore(lore);
            fishingIcon.setItemMeta(fishingMeta);
            fishingMeta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        }

        baseMenu.setItem(15, fishingIcon);

        player.openInventory(baseMenu);


    }


    public static void miningLevelsMenu(Player player, PlayerProfile profile, InventoryClickEvent event, int page) {

        Inventory levelsMenu = Bukkit.createInventory(null, 54, "Mining Levels Page " + page);

        for (int i = 0; i < 54; i++) {
            levelsMenu.setItem(i, createItem(Material.GRAY_STAINED_GLASS_PANE, " "));
        }


        ItemStack filler = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
        ItemMeta fillerMeta = filler.getItemMeta();
        if (fillerMeta != null) {
            fillerMeta.setDisplayName("");
            filler.setItemMeta(fillerMeta);
        }

        List<String> nextPageLore = new ArrayList<>();
        nextPageLore.add("");
        nextPageLore.add("GO TO NEXT PAGE");

        List<String> previousPageLore = new ArrayList<>();
        previousPageLore.add("");
        previousPageLore.add("GO TO PREVIOUS PAGE");


        ItemStack nextPage = new ItemStack(Material.PAPER);
        ItemMeta nextPageMeta = nextPage.getItemMeta();
        ItemStack previousPage = new ItemStack(Material.PAPER);
        ItemMeta previousPageMeta = previousPage.getItemMeta();
        if (nextPageMeta != null) {
            nextPageMeta.setDisplayName("§aNext Page");
            nextPageMeta.setLore(nextPageLore);
            nextPage.setItemMeta(nextPageMeta);
        }
        if (previousPageMeta != null) {
            previousPageMeta.setDisplayName("§aPrevious Page");
            previousPageMeta.setLore(previousPageLore);
            previousPage.setItemMeta(previousPageMeta);
        }

        levelsMenu.setItem(26, nextPage);
        if(page > 1){
            levelsMenu.setItem(35, previousPage);
        }

        List<Integer> pathSlots = List.of(
                0, 9, 18, 27, 36, 45,
                46, 47,
                38, 29, 20, 11, 2,
                3, 4,
                13, 22, 31, 40, 49,
                50, 51,
                42, 33, 24, 15, 6
        );

        int startLevelOffset = (page - 1) * pathSlots.size();

        for (int i = 0; i < pathSlots.size(); i++) {
            int slot = pathSlots.get(i);
            int levelRequirement = startLevelOffset + i + 1;

            Material glassType;
            String colorCode;

            if (profile.miningLevel >= levelRequirement) {
                glassType = Material.LIME_STAINED_GLASS_PANE;
                colorCode = "§a";
            }
            else {
                glassType = Material.BLACK_STAINED_GLASS_PANE;
                colorCode = "§8";
            }
            levelsMenu.setItem(slot, createItem(glassType, colorCode + "Level " + levelRequirement));
        }
        player.openInventory(levelsMenu);
    }

    public static void foragingLevelsMenu(Player player, PlayerProfile profile, InventoryClickEvent event, int page) {

        Inventory foragingLevelsMenu = Bukkit.createInventory(null, 54, "Foraging Levels Page " + page);

        for (int i = 0; i < 54; i++) {
            foragingLevelsMenu.setItem(i, createItem(Material.GRAY_STAINED_GLASS_PANE, " "));
        }

        List<Integer> pathSlots = List.of(
                0, 9, 18, 27, 36, 45,
                46, 47,
                38, 29, 20, 11, 2,
                3, 4,
                13, 22, 31, 40, 49,
                50, 51,
                42, 33, 24, 15, 6
        );
        List<String> nextPageForagingLore = new ArrayList<>();
        nextPageForagingLore.add("");
        nextPageForagingLore.add("GO TO NEXT PAGE");

        List<String> previousPageForagingLore = new ArrayList<>();
        previousPageForagingLore.add("");
        previousPageForagingLore.add("GO TO PREVIOUS PAGE");


        ItemStack nextPageForaging = new ItemStack(Material.PAPER);
        ItemMeta nextPageForagingMeta = nextPageForaging.getItemMeta();
        ItemStack previousForagingPage = new ItemStack(Material.PAPER);
        ItemMeta previousPageForagingMeta = previousForagingPage.getItemMeta();
        if (nextPageForaging != null) {
            nextPageForagingMeta.setDisplayName("§aNext Page");
            nextPageForagingMeta.setLore(nextPageForagingLore);
            nextPageForaging.setItemMeta(nextPageForagingMeta);
        }
        if (previousPageForagingMeta != null) {
            previousPageForagingMeta.setDisplayName("§aPrevious Page");
            previousPageForagingMeta.setLore(previousPageForagingLore);
            previousForagingPage.setItemMeta(previousPageForagingMeta);
        }

        foragingLevelsMenu.setItem(26, nextPageForaging);
        if(page > 1){
            foragingLevelsMenu.setItem(35, previousForagingPage);
        }
        int startLevelOffset = (page - 1) * pathSlots.size();

        for (int i = 0; i < pathSlots.size(); i++) {
            int slot = pathSlots.get(i);
            int levelRequirement = startLevelOffset + i + 1;

            Material glassType;
            String colorCode;

            if (profile.foragingLevel >= levelRequirement) {
                glassType = Material.LIME_STAINED_GLASS_PANE;
                colorCode = "§a";
            }
            else {
                glassType = Material.BLACK_STAINED_GLASS_PANE;
                colorCode = "§8";
        }

            foragingLevelsMenu.setItem(slot, createItem(glassType, colorCode + "Level " + levelRequirement));
        }
        player.openInventory(foragingLevelsMenu);
    }

    public static void combatLevels(Player player, PlayerProfile profile, InventoryClickEvent event) {

        Inventory combatMenu = Bukkit.createInventory(null, 54, "Combat Levels");

        if(event.getView().getTitle().equals("Combat Levels")){
            event.setCancelled(true);
        }

        for (int i = 0; i < 54; i++) {
            combatMenu.setItem(i, createItem(Material.GRAY_STAINED_GLASS_PANE, " "));
        }

        ItemStack combat = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
        ItemMeta combatMeta = combat.getItemMeta();
        if (combatMeta != null) {
            combatMeta.setDisplayName(" ");
            combat.setItemMeta(combatMeta);
        }
        List<Integer> pathSlots = List.of(
                0, 9, 18, 27, 36, 45,
                46, 47,
                38, 29, 20, 11, 2,
                3, 4,
                13, 22, 31, 40, 49,
                50, 51,
                42, 33, 24, 15, 6,
                7, 8,
                17, 26, 35, 44, 53
        );
        for (int i = 0; i < pathSlots.size(); i++) {
            int slot = pathSlots.get(i);
            int levelNumber = i + 1;


            Material glassType;
            String colorCode;

            if (profile.combatLevel >= levelNumber) {
                glassType = Material.LIME_STAINED_GLASS_PANE;
                colorCode = "§a";
            } else {
                glassType = Material.BLACK_STAINED_GLASS_PANE;
                colorCode = "§8";
            }
            combatMenu.setItem(slot, createItem(glassType, colorCode + "Level " + levelNumber));
        }
        player.openInventory(combatMenu);
    }

    public static void fishingLevels(Player player, PlayerProfile profile, InventoryClickEvent event) {

        Inventory fishingMenu = Bukkit.createInventory(null, 54, "Fishing Levels");

        if(event.getView().getTitle().equals("Fishing Levels")){
            event.setCancelled(true);
        }

        for (int i = 0; i < 54; i++) {
            fishingMenu.setItem(i, createItem(Material.GRAY_STAINED_GLASS_PANE, " "));
        }

        ItemStack fishing = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
        ItemMeta fishingMeta = fishing.getItemMeta();
        if (fishingMeta != null) {
            fishingMeta.setDisplayName(" ");
            fishing.setItemMeta(fishingMeta);
        }
        List<Integer> pathSlots = List.of(
                0, 9, 18, 27, 36, 45,
                46, 47,
                38, 29, 20, 11, 2,
                3, 4,
                13, 22, 31, 40, 49,
                50, 51,
                42, 33, 24, 15, 6,
                7, 8,
                17, 26, 35, 44, 53
        );
        for (int i = 0; i < pathSlots.size(); i++) {
            int slot = pathSlots.get(i);
            int levelNumber = i + 1;


            Material glassType;
            String colorCode;

            if (profile.fishingLevel >= levelNumber) {
                glassType = Material.LIME_STAINED_GLASS_PANE;
                colorCode = "§a";
            } else {
                glassType = Material.BLACK_STAINED_GLASS_PANE;
                colorCode = "§8";
            }
            fishingMenu.setItem(slot, createItem(glassType, colorCode + "Level " + levelNumber));
        }
        player.openInventory(fishingMenu);
    }



    private static ItemStack createItem(Material material, String name) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(name);
            item.setItemMeta(meta);
        }
        return item;
    }
}