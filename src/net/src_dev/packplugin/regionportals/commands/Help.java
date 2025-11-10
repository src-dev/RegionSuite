package net.src_dev.packplugin.regionportals.commands;

import org.bukkit.command.CommandSender;

import net.src_dev.packplugin.PackPluginCommand;
import net.src_dev.packplugin.regionportals.RegionPortals;

public class Help extends PackPluginCommand{
	private RegionPortals regionPortals;
	public Help(RegionPortals regionPortals, CommandSender sender){
		super(sender);
		this.regionPortals = regionPortals;
	}
	
	public void execute(){
		if(!sender.hasPermission(regionPortals.permissions().help)){
			regionPortals.sendMessage(sender,  regionPortals.strings().noPermission);
			return;
		}
		for(String s:regionPortals.strings().help) regionPortals.sendMessage(sender,  s);
	}
}
