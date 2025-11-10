package net.src_dev.packplugin.regionportals.commands;

import org.bukkit.command.CommandSender;

import net.src_dev.packplugin.PackPluginCommand;
import net.src_dev.packplugin.regionportals.RegionPortals;

public class Reload extends PackPluginCommand{
	private RegionPortals regionPortals;
	public Reload(RegionPortals regionPortals, CommandSender sender){
		super(sender);
		this.regionPortals = regionPortals;
	}
	
	public void execute(){
		if(!sender.hasPermission(regionPortals.permissions().reload)){
			regionPortals.sendMessage(sender, regionPortals.strings().noPermission);
			return;
		}
		regionPortals.reload();
		regionPortals.sendMessage(sender, regionPortals.strings().reloaded);
	}
}
