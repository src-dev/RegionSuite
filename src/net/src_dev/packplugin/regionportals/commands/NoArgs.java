package net.src_dev.packplugin.regionportals.commands;

import org.bukkit.command.CommandSender;

import net.src_dev.packplugin.PackPluginCommand;
import net.src_dev.packplugin.regionportals.RegionPortals;

public class NoArgs extends PackPluginCommand{
	private RegionPortals regionPortals;
	public NoArgs(RegionPortals regionPortals, CommandSender sender){
		super(sender);
		this.regionPortals = regionPortals;
	}
	
	public void execute(){
		regionPortals.sendMessage(sender, regionPortals.strings().info);
	}
}
