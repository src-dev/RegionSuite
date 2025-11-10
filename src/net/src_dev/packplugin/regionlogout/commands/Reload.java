package net.src_dev.packplugin.regionlogout.commands;

import org.bukkit.command.CommandSender;

import net.src_dev.packplugin.PackPluginCommand;
import net.src_dev.packplugin.regionlogout.RegionLogout;

public class Reload extends PackPluginCommand{
	private RegionLogout regionLogout;
	public Reload(RegionLogout regionLogout, CommandSender sender){
		super(sender);
		this.regionLogout = regionLogout;
	}
	
	public void execute(){
		if(!sender.hasPermission(regionLogout.permissions().reload)){
			regionLogout.sendMessage(sender, regionLogout.strings().noPermission);
			return;
		}
		regionLogout.reload();
		regionLogout.sendMessage(sender, regionLogout.strings().reloaded);
	}
}