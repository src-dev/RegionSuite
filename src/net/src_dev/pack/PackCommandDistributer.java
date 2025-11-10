package net.src_dev.pack;

import org.bukkit.command.CommandSender;

public abstract class PackCommandDistributer {
	public Pack pack;
	public PackCommandDistributer(Pack pack){
		this.pack = pack;
	}
	public abstract void distribute(CommandSender sender, String[] args);
}
