package net.src_dev.packplugin.regionportals;

import java.util.List;

import org.bukkit.configuration.file.FileConfiguration;

import net.src_dev.packplugin.PackPluginStrings;

public class Strings extends PackPluginStrings{
	public String info;
	public String noPermission;
	public List<String> help;
	public String reloaded;
	public String worldNonExistant;
	public String invalidArguments;
	public String regionRemoved;
	public String regionNotInConfig;
	public String teleportNonExistant;
	public String regionSet;
	public String commandNonExistant;
	public void loadStrings(FileConfiguration config){
		info = config.getString("RegionPortals.strings.info");
		noPermission = config.getString("RegionPortals.strings.noPermission");
		help = config.getStringList("RegionPortals.strings.help");
		reloaded = config.getString("RegionPortals.strings.reloaded");
		worldNonExistant = config.getString("RegionPortals.strings.worldNonExistant");
		regionRemoved = config.getString("RegionPortals.strings.regionRemoved");
		regionNotInConfig = config.getString("RegionPortals.strings.regionNotInConfig");
		invalidArguments = config.getString("RegionPortals.strings.invalidArguments");
		teleportNonExistant = config.getString("RegionPortals.strings.teleportNonExistant");
		regionSet = config.getString("RegionPortals.strings.regionSet");
		commandNonExistant = config.getString("RegionPortals.strings.commandNonExistant");
	}
}
