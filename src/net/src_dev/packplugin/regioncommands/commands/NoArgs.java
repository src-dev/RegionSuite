package net.src_dev.packplugin.regioncommands.commands;

import org.bukkit.command.CommandSender;

import net.src_dev.packplugin.PackPluginCommand;
import net.src_dev.packplugin.regioncommands.RegionCommands;

public class NoArgs extends PackPluginCommand{
	private RegionCommands regionCommands;
	public NoArgs(RegionCommands regionCommands, CommandSender sender){
		super(sender);
		this.regionCommands = regionCommands;
	}
	
	public void execute(){
		regionCommands.sendMessage(sender, regionCommands.strings().info);
	}
}
