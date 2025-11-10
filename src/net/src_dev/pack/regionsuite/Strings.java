package net.src_dev.pack.regionsuite;

import java.util.List;

import org.bukkit.configuration.file.FileConfiguration;

import net.src_dev.pack.PackStrings;

public class Strings extends PackStrings{
	public final static String version = "1.1.1";
	public final static String[] enableInfo = new String[]{ 
		"[RegionSuite] Version " + version,
		"[RegionSuite] Successfully Enabled."
	};
	public final static String[] disableInfo = new String[]{
		"[RegionSuite] Version " + version,
		"[RegionSuite] Disabled."
	};
	
	public static String noPermission;
	public static String reloaded;
	public static String commandNonExistant;
	public static String teleportSet;
	public static String teleportDeleted;
	public static String cannotBeRunFromConsole;
	public static String invalidArguments;
	public static String teleportNonExistant;
	public static List<String> help;
	public static List<String> info;
	public void loadStrings(FileConfiguration config){
		noPermission = config.getString("strings.noPermission");
		reloaded = config.getString("strings.reloaded");
		commandNonExistant = config.getString("strings.commandNonExistant");
		teleportSet = config.getString("strings.teleportSet");
		teleportDeleted = config.getString("strings.teleportDeleted");
		cannotBeRunFromConsole = config.getString("strings.cannotBeRunFromConsole");
		invalidArguments = config.getString("strings.invalidArguments");
		teleportNonExistant = config.getString("strings.teleportNonExistant");
		help = config.getStringList("strings.help");
		info = config.getStringList("strings.info");
	}
}
