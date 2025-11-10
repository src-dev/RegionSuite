package net.src_dev.packplugin.regioncommands;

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
	public String regionSet;
	public String commandNonExistant;
	public String commandListNonExistant;
	public void loadStrings(FileConfiguration config) {
		info = config.getString("RegionCommands.strings.info");
		noPermission = config.getString("RegionCommands.strings.noPermission");
		help = config.getStringList("RegionCommands.strings.help");
		reloaded = config.getString("RegionCommands.strings.reloaded");
		worldNonExistant = config.getString("RegionCommands.strings.worldNonExistant");
		regionRemoved = config.getString("RegionCommands.strings.regionRemoved");
		regionNotInConfig = config.getString("RegionCommands.strings.regionNotInConfig");
		invalidArguments = config.getString("RegionCommands.strings.invalidArguments");
		regionSet = config.getString("RegionCommands.strings.regionSet");
		commandNonExistant = config.getString("RegionCommands.strings.commandNonExistant");
		commandListNonExistant = config.getString("RegionCommands.strings.commandListNonExistant");
	}
}
