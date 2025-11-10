package net.src_dev.packplugin.regionplayers;

import net.src_dev.pack.Pack;
import net.src_dev.packplugin.PackWorldGuardPlugin;

public class RegionPlayers extends PackWorldGuardPlugin{	
	public RegionPlayers(Pack pack){
		super(pack);
	}
	
	public void onEnable(){
		setCommandLabels(new String[]{"regionplayers", "regplayers"});
		initializeCommandDistributer(new CommandDistributer(this));
		initializePermissions(new Permissions());
		initializeStrings(new Strings());
		loadStrings();
	}
	public void onDisable(){
		
	}	
	public void reload(){
		reloadConfig();				
		loadStrings();
	}
	public Permissions permissions(){
		return (Permissions) getPermissions();
	}
	public Strings strings(){
		return (Strings) getStrings();
	}
}
