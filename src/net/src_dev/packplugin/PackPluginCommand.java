package net.src_dev.packplugin;

import org.bukkit.command.CommandSender;

public abstract class PackPluginCommand {
	public CommandSender sender;
	public String[] args;
	public PackPluginCommand(CommandSender sender){
		this.sender = sender;
	}
	public PackPluginCommand(CommandSender sender, String[] args){
		this.sender = sender;
		this.args = args;
	}
	public abstract void execute();
}
