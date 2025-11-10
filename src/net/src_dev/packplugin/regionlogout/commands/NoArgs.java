package net.src_dev.packplugin.regionlogout.commands;

import org.bukkit.command.CommandSender;

import net.src_dev.packplugin.PackPluginCommand;
import net.src_dev.packplugin.regionlogout.RegionLogout;

public class NoArgs extends PackPluginCommand{
	private RegionLogout regionLogout;
	public NoArgs(RegionLogout regionLogout, CommandSender sender){
		super(sender);
		this.regionLogout = regionLogout;
	}
	
	public void execute(){
		regionLogout.sendMessage(sender, regionLogout.strings().info);
	}
}
