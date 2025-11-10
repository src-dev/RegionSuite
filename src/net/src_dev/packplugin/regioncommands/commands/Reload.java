package net.src_dev.packplugin.regioncommands.commands;

import org.bukkit.command.CommandSender;

import net.src_dev.packplugin.PackPluginCommand;
import net.src_dev.packplugin.regioncommands.RegionCommands;

public class Reload extends PackPluginCommand{
	private RegionCommands regionCommands;
	public Reload(RegionCommands regionCommands, CommandSender sender){
		super(sender);
		this.regionCommands = regionCommands;
	}
	
	public void execute(){
		if(!sender.hasPermission(regionCommands.permissions().reload)){
			regionCommands.sendMessage(sender, regionCommands.strings().noPermission);
			return;
		}
		regionCommands.reload();
		regionCommands.sendMessage(sender, regionCommands.strings().reloaded);
	}
}
