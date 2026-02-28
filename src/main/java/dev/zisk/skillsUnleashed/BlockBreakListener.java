package dev.zisk.skillsUnleashed;

import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.player.PlayerFishEvent;

import java.util.UUID;

public class BlockBreakListener implements Listener {

    private final SkillsUnleashed plugin;

    public BlockBreakListener(SkillsUnleashed plugin){
        this.plugin = plugin;
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        Player player = event.getPlayer();
        String blockName = event.getBlock().getType().name();
        UUID uuid = event.getPlayer().getUniqueId();

        PlayerProfile profile = plugin.getPlayerProfiles().computeIfAbsent(uuid, k -> new PlayerProfile());

        double miningXP = plugin.getXPConfig().getDouble("Mining." + blockName, 0.0);
        if (miningXP > 0) {
            handleXpGain(player, profile, miningXP, "Mining");
            return;
        }

        double foragingXP = plugin.getXPConfig().getDouble("Foraging." + blockName, 0.0);
        if (foragingXP > 0) {
            handleXpGain(player, profile, foragingXP, "Foraging");
        }

    }
    @EventHandler
    public void onCatchFish(PlayerFishEvent event) {
        Player player = event.getPlayer();
        UUID uuid = event.getPlayer().getUniqueId();
        if (event.getState() != PlayerFishEvent.State.CAUGHT_FISH) return;
        if (!(event.getCaught() instanceof org.bukkit.entity.Item caughtItem)) return;

        String fishName = caughtItem.getItemStack().getType().name();
        PlayerProfile profile = plugin.getPlayerProfiles().computeIfAbsent(uuid, k -> new PlayerProfile());
        double fishingXP = plugin.getXPConfig().getDouble("Fishing." + fishName, 0.0);
        if (fishingXP > 0) {
            handleXpGain(player, profile, fishingXP, "Fishing");
            return;
        }

    }
       private void handleXpGain(Player player, PlayerProfile profile, double amount, String skill) {
           switch (skill) {
               case "Mining" -> {
                   profile.miningXP += amount;

                   player.spigot().sendMessage(net.md_5.bungee.api.ChatMessageType.ACTION_BAR,
                           new net.md_5.bungee.api.chat.TextComponent("§b+ " + amount + " Mining XP §7(" + profile.miningXP + "/" + (profile.miningLevel * 100) + ")"));

                   while (profile.miningXP >= (profile.miningLevel * 100)) {
                       double miningXpNeeded = profile.miningLevel * 100;
                       profile.miningXP -= miningXpNeeded;
                       profile.miningLevel++;

                       player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0f, 1.0f);
                       player.sendMessage("§b§lLEVEL UP! §7You are now Mining Level §f" + profile.miningLevel);
                   }
               }
               case "Foraging" -> {
                   profile.foragingXP += amount;

                   player.spigot().sendMessage(net.md_5.bungee.api.ChatMessageType.ACTION_BAR,
                           new net.md_5.bungee.api.chat.TextComponent("§b+ " + amount + " Foraging XP §7(" + profile.foragingXP + "/" + (profile.foragingLevel * 100) + ")"));

                   while (profile.foragingXP >= (profile.foragingLevel * 100)) {
                       double foragingXpNeeded = profile.foragingLevel * 100;
                       profile.foragingXP -= foragingXpNeeded;
                       profile.foragingLevel++;

                       player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0f, 1.0f);
                       player.sendMessage("§6§lLEVEL UP! §7You are now Foraging Level §f" + profile.foragingLevel);
                   }
               }
               case "Combat" -> {
                   profile.combatXP += amount;

                   player.spigot().sendMessage(net.md_5.bungee.api.ChatMessageType.ACTION_BAR,
                           new net.md_5.bungee.api.chat.TextComponent("§b+ " + amount + " Combat XP §7(" + profile.combatXP + "/" + (profile.combatLevel * 100) + ")"));

                   while (profile.combatXP >= (profile.combatLevel * 100)) {
                       double combatXpNeeded = profile.combatLevel * 100;
                       profile.combatXP -= combatXpNeeded;
                       profile.combatLevel++;

                       player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0f, 1.0f);
                       player.sendMessage("§6§lLEVEL UP! §7You are now Combat Level §f" + profile.combatLevel);
                   }
               }
               case "Fishing" -> {
                   profile.fishingXP += amount;

                   player.spigot().sendMessage(net.md_5.bungee.api.ChatMessageType.ACTION_BAR,
                           new net.md_5.bungee.api.chat.TextComponent("§b+ " + amount + " Fishing XP §b(" + profile.fishingXP + "/" + (profile.fishingLevel * 100) + ")"));

                   while (profile.fishingXP >= (profile.fishingLevel * 100)) {
                       double fishingXpNeeded = profile.fishingLevel * 100;
                       profile.fishingXP -= fishingXpNeeded;
                       profile.fishingLevel++;

                       player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0f, 1.0f);
                       player.sendMessage("§b§lLEVEL UP! §bYou are now Fishing Level §f" + profile.fishingLevel);
                   }
               }
           }
    }
}

