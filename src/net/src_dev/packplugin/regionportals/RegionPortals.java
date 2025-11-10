package net.src_dev.packplugin.regionportals;

import java.util.ArrayList;
import java.util.HashMap;

import org.bukkit.World;

import net.src_dev.pack.Pack;
import net.src_dev.packplugin.PackWorldGuardPlugin;
import net.src_dev.packplugin.regionportals.listeners.PlayerMoveListener;

public class RegionPortals extends PackWorldGuardPlugin{
	public HashMap<String, HashMap<String, String>> configHashMap;
	private HashMap<String, String> regionsHashMap;
	public RegionPortals(Pack pack){
		super(pack);
	}
	public void onEnable(){
		setCommandLabels(new String[]{"regionportals", "regportals"});	
		initializeCommandDistributer(new CommandDistributer(this));
		initializePermissions(new Permissions());
		initializeStrings(new Strings());
		loadWorldsToConfig();		
		loadStrings();		
		loadConfigHashMap();
		registerEvents(new PlayerMoveListener(this));
	}
	public void onDisable(){
		
	}
	public void reload(){
		reloadConfig();			
		loadWorldsToConfig();		
		loadStrings();		
		loadConfigHashMap();
	}
	private void loadWorldsToConfig(){	
		for(World w:getPack().getServer().getWorlds()){
			if(!getPack().getConfig().contains("RegionPortals.worlds." + w.getName() + ".regions")) getPack().getConfig().set("RegionPortals.worlds." + w.getName() + ".regions", new ArrayList<String>());
		}
		getPack().saveConfig();
	}
	public void loadConfigHashMap(){
		configHashMap = new HashMap<String, HashMap<String, String>>();
		for(String w:getPack().getConfig().getConfigurationSection("RegionPortals.worlds").getKeys(false)){
			regionsHashMap = new HashMap<String, String>();
			try{
				for(String r:getPack().getConfig().getConfigurationSection("RegionPortals.worlds." + w + ".regions").getKeys(false)){
					regionsHashMap.put(r, getPack().getConfig().getString("RegionPortals.worlds." + w + ".regions." + r));
				}
			}catch(NullPointerException e){
				continue;
			}
			configHashMap.put(w, regionsHashMap);
		}
	}
	public Permissions permissions(){
		return (Permissions) getPermissions();
	}
	public Strings strings(){
		return (Strings) getStrings();
	}
}
