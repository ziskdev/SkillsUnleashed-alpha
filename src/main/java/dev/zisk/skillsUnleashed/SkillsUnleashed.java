package dev.zisk.skillsUnleashed;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.util.HashMap;
import java.util.UUID;

public final class SkillsUnleashed extends JavaPlugin {

    private FileConfiguration xpConfig;
    private File xpConfigFile;

    private final HashMap<UUID, PlayerProfile> playerProfiles = new HashMap<>();

    @Override
    public void onEnable() {
        StatsCommand handler = new StatsCommand(this);
        getLogger().info("SkillsUnleashed has been Enabled!");
        getServer().getPluginManager().registerEvents(new CombatListener(this), this);
        getServer().getPluginManager().registerEvents(new MenuListener(this), this);
        getServer().getPluginManager().registerEvents(new BlockBreakListener(this), this);
        getCommand("skills").setExecutor(handler);
        getCommand("stats").setExecutor(new StatsCommand(this));
        saveDefaultConfig();
        loadPlayerData();
        createXPConfig();
        saveDefaultConfig();
    }

    @Override
    public void onDisable() {
        savePlayerData();
    }

        public HashMap<UUID, PlayerProfile> getPlayerProfiles(){
        return playerProfiles;
        }

        public void savePlayerData(){
        for (UUID uuid : playerProfiles.keySet()){
            PlayerProfile profile = playerProfiles.get(uuid);
            getConfig().set("players." + uuid + ".miningLevel", profile.miningLevel);
            getConfig().set("players." + uuid + ".miningXP", profile.miningXP);
            getConfig().set("players." + uuid + ".foragingXP", profile.foragingXP);
            getConfig().set("players." + uuid + ".foragingLevel", profile.foragingLevel);
            getConfig().set("players." + uuid + ".combatLevel", profile.combatLevel);
            getConfig().set("players." + uuid + ".combatXP", profile.combatXP);
            getConfig().set("players." + uuid + ".fishingLevel", profile.fishingLevel);
            getConfig().set("players." + uuid + ".fishingXP", profile.fishingXP);
        }
        saveConfig();
        }
        public void loadPlayerData(){
        if(getConfig().getConfigurationSection("players") == null) return;

        for (String key : getConfig().getConfigurationSection("players").getKeys(false)) {
            UUID uuid = UUID.fromString(key);
            PlayerProfile profile = new PlayerProfile();
            profile.miningLevel = getConfig().getInt("players." + key + ".miningLevel");
            profile.miningXP = getConfig().getDouble("players." + key + ".miningXP");
            profile.foragingLevel = getConfig().getInt("players." + key + ".foragingLevel");
            profile.foragingXP = getConfig().getDouble("players." + key + ".foragingXP");
            profile.combatLevel = getConfig().getInt("players." + key + ".combatLevel");
            profile.combatXP = getConfig().getDouble("players." + key + ".combatXP");
            profile.fishingLevel = getConfig().getInt("players." + key + ".fishingLevel");
            profile.fishingXP =  getConfig().getDouble("players." + key + ".fishingXP");


            playerProfiles.put(uuid, profile);
        }
        }

        public void createXPConfig(){
        xpConfigFile = new File(getDataFolder(), "XP_config.yml");
        if(!xpConfigFile.exists()){
            xpConfigFile.getParentFile().mkdirs();
            saveResource("XP_config.yml", false);
        }
        xpConfig = YamlConfiguration.loadConfiguration(xpConfigFile);
        }
        public FileConfiguration getXPConfig(){
        return this.xpConfig;
        }
        public void reloadCustomConfigs() {
        createXPConfig();


    }
}
