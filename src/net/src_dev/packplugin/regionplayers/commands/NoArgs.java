package net.src_dev.packplugin.regionplayers.commands;

import org.bukkit.command.CommandSender;

import net.src_dev.packplugin.PackPluginCommand;
import net.src_dev.packplugin.regionplayers.RegionPlayers;

public class NoArgs extends PackPluginCommand{	
	private RegionPlayers regionPlayers;
	public NoArgs(RegionPlayers regionPlayers, CommandSender sender){
		super(sender);
		this.regionPlayers = regionPlayers;
	}
	
	public void execute(){
		regionPlayers.sendMessage(sender, regionPlayers.strings().info);
	}
}
