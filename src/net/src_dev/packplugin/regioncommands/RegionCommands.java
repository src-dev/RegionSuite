package net.src_dev.packplugin.regioncommands;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.bukkit.World;

import net.src_dev.pack.Pack;
import net.src_dev.packplugin.PackWorldGuardPlugin;
import net.src_dev.packplugin.regioncommands.listeners.PlayerEnterRegionListener;

public class RegionCommands extends PackWorldGuardPlugin{
	public HashMap<String, HashMap<String, String>> configHashMap;
	private HashMap<String, String> regionsHashMap;
	public HashMap<String, List<String>> commandListsHashMap;
	public RegionCommands(Pack pack){
		super(pack);
	}
	public void onEnable(){
		setCommandLabels(new String[]{"regioncommands", "regcommands"});
		initializeCommandDistributer(new CommandDistributer(this));
		initializePermissions(new Permissions());
		initializeStrings(new Strings());
		loadWorldsToConfig();		
		loadStrings();		
		loadConfigHashMap();
		loadCommandListsHashMap();
		registerEvents(new PlayerEnterRegionListener(this));
	}
	public void onDisable(){
		
	}
	public void reload(){
		reloadConfig();			
		loadWorldsToConfig();		
		loadStrings();	
		loadConfigHashMap();
		loadCommandListsHashMap();
	}
	private void loadWorldsToConfig(){	
		for(World w:getPack().getServer().getWorlds()){
			if(!getPack().getConfig().contains("RegionCommands.worlds." + w.getName() + ".regions")) getPack().getConfig().set("RegionCommands.worlds." + w.getName() + ".regions", new ArrayList<String>());
		}
		getPack().saveConfig();
	}
	public void loadConfigHashMap(){
		configHashMap = new HashMap<String, HashMap<String, String>>();
		for(String w:getPack().getConfig().getConfigurationSection("RegionCommands.worlds").getKeys(false)){
			regionsHashMap = new HashMap<String, String>();
			try{
				for(String r:getPack().getConfig().getConfigurationSection("RegionCommands.worlds." + w + ".regions").getKeys(false)){
					regionsHashMap.put(r, getPack().getConfig().getString("RegionCommands.worlds." + w + ".regions." + r));
				}
			}catch(NullPointerException e){
				continue;
			}
			configHashMap.put(w, regionsHashMap);
		}
	}
	private void loadCommandListsHashMap(){
		commandListsHashMap = new HashMap<String, List<String>>();
		try{
			for(String s:getPack().getConfig().getConfigurationSection("RegionCommands.commandLists").getKeys(false)){
				commandListsHashMap.put(s, getPack().getConfig().getStringList("RegionCommands.commandLists." + s));
			}
		}catch(NullPointerException e){}
	}
	public Permissions permissions(){
		return (Permissions) getPermissions();
	}
	public Strings strings(){
		return (Strings) getStrings();
	}
}
