package net.src_dev.packplugin.regionplayers;

import org.bukkit.command.CommandSender;

import net.src_dev.packplugin.PackPluginCommandDistributer;
import net.src_dev.packplugin.regionplayers.commands.Help;
import net.src_dev.packplugin.regionplayers.commands.NoArgs;
import net.src_dev.packplugin.regionplayers.commands.Reload;
import net.src_dev.packplugin.regionplayers.commands.RunCmd;
import net.src_dev.packplugin.regionplayers.commands.TpAll;
import net.src_dev.packplugin.regionplayers.commands.TpAllHere;

public class CommandDistributer extends PackPluginCommandDistributer{
	private RegionPlayers regionPlayers;
	public CommandDistributer(RegionPlayers regionPlayers){
		this.regionPlayers = regionPlayers;
	}
	
	public void distribute(CommandSender sender, String[] args){
		if(args.length == 0){
			new NoArgs(regionPlayers, sender).execute();
			return;
		}
		if(args[0].equalsIgnoreCase("reload")){
			new Reload(regionPlayers, sender).execute();
			return;
		}
		if(args[0].equalsIgnoreCase("tpall")){
			new TpAll(regionPlayers, sender, args).execute();
			return;
		}
		if(args[0].equalsIgnoreCase("tpallhere")){
			new TpAllHere(regionPlayers, sender, args).execute();
			return;
		}
		if(args[0].equalsIgnoreCase("help")){
			new Help(regionPlayers, sender).execute();
			return;
		}
		if(args[0].equalsIgnoreCase("runcmd")){
			new RunCmd(regionPlayers, sender, args).execute();
			return;
		}
		regionPlayers.sendMessage(sender, regionPlayers.strings().commandNonExistant);
		return;
	}
}
