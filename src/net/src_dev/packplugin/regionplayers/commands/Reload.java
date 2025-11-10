package net.src_dev.packplugin.regionplayers.commands;

import org.bukkit.command.CommandSender;

import net.src_dev.packplugin.PackPluginCommand;
import net.src_dev.packplugin.regionplayers.RegionPlayers;

public class Reload extends PackPluginCommand{
	private RegionPlayers regionPlayers;
	public Reload(RegionPlayers regionPlayers, CommandSender sender){
		super(sender);
		this.regionPlayers = regionPlayers;
	}	
	public void execute(){
		if(!sender.hasPermission(regionPlayers.permissions().reload)){
			regionPlayers.sendMessage(sender, regionPlayers.strings().noPermission);
			return;
		}
		regionPlayers.reload();
		regionPlayers.sendMessage(sender, regionPlayers.strings().reloaded);
	}
}
