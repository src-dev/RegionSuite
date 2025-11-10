package net.src_dev.packplugin;

import org.bukkit.command.CommandSender;

public abstract class PackPluginCommandDistributer {
	public abstract void distribute(CommandSender sender, String[] args);
}
