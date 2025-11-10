package net.src_dev.pack.regionsuite;

import java.util.ArrayList;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.event.HandlerList;

import net.src_dev.pack.Pack;
import net.src_dev.packplugin.PackPlugin;
import net.src_dev.packplugin.regioncommands.RegionCommands;
import net.src_dev.packplugin.regionlogout.RegionLogout;
import net.src_dev.packplugin.regionplayers.RegionPlayers;
import net.src_dev.packplugin.regionportals.RegionPortals;

public final class RegionSuite extends Pack{	
	//packplugin plugins
	private PackPlugin regionLogout;
	private PackPlugin regionPlayers;
	private PackPlugin regionPortals;
	private PackPlugin regionCommands;
	
	@Override
	public void onEnable(){	
		setCommandLabels(new String[]{"regionsuite", "regsuite"});
		initializeCommandDistributer(new CommandDistributer(this));
		enabledPluginsList = new ArrayList<String>();
		
		//packplugin plugins
		regionLogout = new RegionLogout(this);
		regionPlayers = new RegionPlayers(this);
		regionPortals = new RegionPortals(this);
		regionCommands = new RegionCommands(this);
		
		getConfig().options().copyDefaults(true);
		saveDefaultConfig();
		
		loadStrings(new Strings());
		
		//packplugin plugins
		if(getConfig().getBoolean("RegionLogout.enabled")){
			enabledPluginsList.add("RegionLogout");
			regionLogout.onEnable();
		}
		if(getConfig().getBoolean("RegionPlayers.enabled")){
			enabledPluginsList.add("RegionPlayers");
			regionPlayers.onEnable();
		}
		if(getConfig().getBoolean("RegionPortals.enabled")){
			enabledPluginsList.add("RegionPortals");
			regionPortals.onEnable();
		}
		if(getConfig().getBoolean("RegionCommands.enabled")){
			enabledPluginsList.add("RegionCommands");
			regionCommands.onEnable();
		}
		
		for(String s:Strings.enableInfo) logInfo(s);
	}
	@Override
	public void onDisable(){		
		HandlerList.unregisterAll(this);
		
		//packplugin plugins
		if(getConfig().getBoolean("RegionLogout.enabled")) regionLogout.onDisable();
		if(getConfig().getBoolean("RegionPlayers.enabled")) regionPlayers.onDisable();
		if(getConfig().getBoolean("RegionPortals.enabled")) regionPortals.onDisable();
		if(getConfig().getBoolean("RegionCommands.enabled")) regionCommands.onDisable();
		
		reloadConfig();
		
		for(String s:Strings.disableInfo) logInfo(s);
	}
	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args){
		if(super.onCommand(sender, cmd, label, args)) return true;
		
		//packplugin plugins
		if(getConfig().getBoolean("RegionLogout.enabled")) if(regionLogout.onCommand(sender, cmd, label, args)) return true;
		if(getConfig().getBoolean("RegionPlayers.enabled")) if(regionPlayers.onCommand(sender, cmd, label, args)) return true;
		if(getConfig().getBoolean("RegionPortals.enabled")) if(regionPortals.onCommand(sender, cmd, label, args)) return true;
		if(getConfig().getBoolean("RegionCommands.enabled")) if(regionCommands.onCommand(sender, cmd, label, args)) return true;
		
		return false;
	}
}
