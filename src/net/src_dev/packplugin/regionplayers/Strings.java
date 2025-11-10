package net.src_dev.packplugin.regionplayers;

import java.util.List;

import org.bukkit.configuration.file.FileConfiguration;

import net.src_dev.packplugin.PackPluginStrings;

public class Strings extends PackPluginStrings{	
	public String info;
	public String commandNonExistant;
	public String reloaded;
	public String noPermission;
	public String invalidArguments;
	public String regionNonExistant;
	public String regionEmpty;
	public String cannotBeRunFromConsole;
	public String playersTeleported;
	public String teleportNonExistant;
	public String worldNonExistant;
	public List<String> help;
	public String commandRun;
	
	public void loadStrings(FileConfiguration config){
		info = config.getString("RegionPlayers.strings.info");
		commandNonExistant = config.getString("RegionPlayers.strings.commandNonExistant");
		reloaded = config.getString("RegionPlayers.strings.reloaded");
		noPermission = config.getString("RegionPlayers.strings.noPermission");
		invalidArguments = config.getString("RegionPlayers.strings.invalidArguments");
		regionNonExistant = config.getString("RegionPlayers.strings.regionNonExistant");
		regionEmpty = config.getString("RegionPlayers.strings.regionEmpty");
		cannotBeRunFromConsole = config.getString("RegionPlayers.strings.cannotBeRunFromConsole");
		playersTeleported = config.getString("RegionPlayers.strings.playersTeleported");
		teleportNonExistant = config.getString("RegionPlayers.strings.teleportNonExistant");
		worldNonExistant = config.getString("RegionPlayers.strings.worldNonExistant");
		help = config.getStringList("RegionPlayers.strings.help");
		commandRun = config.getString("RegionPlayers.strings.commandRun");
	}
}
