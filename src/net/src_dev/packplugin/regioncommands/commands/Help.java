package net.src_dev.packplugin.regioncommands.commands;

import org.bukkit.command.CommandSender;

import net.src_dev.packplugin.PackPluginCommand;
import net.src_dev.packplugin.regioncommands.RegionCommands;

public class Help extends PackPluginCommand{
	private RegionCommands regionCommands;
	public Help(RegionCommands regionCommands, CommandSender sender){
		super(sender);
		this.regionCommands = regionCommands;
	}
	
	public void execute(){
		if(!sender.hasPermission(regionCommands.permissions().help)){
			regionCommands.sendMessage(sender,  regionCommands.strings().noPermission);
			return;
		}
		for(String s:regionCommands.strings().help) regionCommands.sendMessage(sender,  s);
	}
}
