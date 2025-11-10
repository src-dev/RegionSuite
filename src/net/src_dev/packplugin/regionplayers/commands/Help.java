package net.src_dev.packplugin.regionplayers.commands;

import org.bukkit.command.CommandSender;

import net.src_dev.packplugin.PackPluginCommand;
import net.src_dev.packplugin.regionplayers.RegionPlayers;

public class Help extends PackPluginCommand{
	private RegionPlayers regionPlayers;
	public Help(RegionPlayers regionPlayers, CommandSender sender){
		super(sender);
		this.regionPlayers = regionPlayers;
	}
	
	public void execute(){
		if(!sender.hasPermission(regionPlayers.permissions().help)){
			regionPlayers.sendMessage(sender, regionPlayers.strings().noPermission);
			return;
		}
		for(String s:regionPlayers.strings().help) regionPlayers.sendMessage(sender,  s);
	}
}
