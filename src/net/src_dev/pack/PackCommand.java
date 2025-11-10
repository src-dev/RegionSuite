package net.src_dev.pack;

import org.bukkit.command.CommandSender;

public abstract class PackCommand {
	public Pack pack;
	public CommandSender sender;
	public String[] args;
	public PackCommand(Pack pack, CommandSender sender){
		this.pack = pack;
		this.sender = sender;
	}
	public PackCommand(Pack pack, CommandSender sender, String[] args){
		this.pack = pack;
		this.sender = sender;
		this.args = args;
	}
	public abstract void execute();
}
