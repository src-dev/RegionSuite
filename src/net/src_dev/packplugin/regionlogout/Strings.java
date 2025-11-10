package net.src_dev.packplugin.regionlogout;

import java.util.List;

import org.bukkit.configuration.file.FileConfiguration;

import net.src_dev.packplugin.PackPluginStrings;


public class Strings extends PackPluginStrings{	
	public String commandNonExistant;
	public String info;
	public String noPermission;
	public String teleportNonExistant;
	public List<String> help;
	public String reloaded;
	public String invalidArguments;
	public String worldNonExistant;
	public String regionNotInConfig;
	public String regionRemoved;
	public String regionSet;
	
	public void loadStrings(FileConfiguration config){
		info = config.getString("RegionLogout.strings.info");
		commandNonExistant = config.getString("RegionLogout.strings.commandNonExistant");
		noPermission = config.getString("RegionLogout.strings.noPermission");
		teleportNonExistant = config.getString("RegionLogout.strings.teleportNonExistant");
		help = config.getStringList("RegionLogout.strings.help");
		reloaded = config.getString("RegionLogout.strings.reloaded");
		invalidArguments = config.getString("RegionLogout.strings.invalidArguments");
		worldNonExistant = config.getString("RegionLogout.strings.worldNonExistant");
		regionNotInConfig = config.getString("RegionLogout.strings.regionNotInConfig");
		regionRemoved = config.getString("RegionLogout.strings.regionRemoved");
		regionSet = config.getString("RegionLogout.strings.regionSet");
	}
}
