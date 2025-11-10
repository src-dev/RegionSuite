package net.src_dev.packplugin.regionlogout.commands;

import org.bukkit.command.CommandSender;

import net.src_dev.packplugin.PackPluginCommand;
import net.src_dev.packplugin.regionlogout.RegionLogout;

public class Help extends PackPluginCommand{
	private RegionLogout regionLogout;
	public Help(RegionLogout regionLogout, CommandSender sender){
		super(sender);
		this.regionLogout = regionLogout;
	}
	
	public void execute(){
		if(!sender.hasPermission(regionLogout.permissions().help)){
			regionLogout.sendMessage(sender,  regionLogout.strings().noPermission);
			return;
		}
		for(String s:regionLogout.strings().help) regionLogout.sendMessage(sender,  s);
	}
}
