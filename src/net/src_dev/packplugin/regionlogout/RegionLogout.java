package net.src_dev.packplugin.regionlogout;

import java.util.ArrayList;

import org.bukkit.World;

import net.src_dev.pack.Pack;
import net.src_dev.packplugin.PackWorldGuardPlugin;
import net.src_dev.packplugin.regionlogout.listeners.PlayerLogoutListener;

public class RegionLogout extends PackWorldGuardPlugin{	
	public RegionLogout(Pack pack){
		super(pack);
	}
	
	public void onEnable(){
		setCommandLabels(new String[]{"regionlogout", "reglogout"});
		initializeCommandDistributer(new CommandDistributer(this));
		initializePermissions(new Permissions());
		initializeStrings(new Strings());
		loadWorldsToConfig();
		loadStrings();		
		registerEvents(new PlayerLogoutListener(this));
	}	
	public void onDisable(){
		
	}		
	public void reload(){
		reloadConfig();
		loadWorldsToConfig();
		loadStrings();
	}
	private void loadWorldsToConfig(){	
		for(World w:getPack().getServer().getWorlds()){
			if(!getPack().getConfig().contains("RegionLogout.worlds." + w.getName() + ".regions")) getPack().getConfig().set("RegionLogout.worlds." + w.getName() + ".regions", new ArrayList<String>());
		}
		getPack().saveConfig();
	}
	public Permissions permissions(){
		return (Permissions) getPermissions();
	}
	public Strings strings(){
		return (Strings) getStrings();
	}
}
