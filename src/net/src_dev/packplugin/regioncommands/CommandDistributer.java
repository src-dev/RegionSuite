package net.src_dev.packplugin.regioncommands;

import org.bukkit.command.CommandSender;

import net.src_dev.packplugin.PackPluginCommandDistributer;
import net.src_dev.packplugin.regioncommands.commands.Help;
import net.src_dev.packplugin.regioncommands.commands.NoArgs;
import net.src_dev.packplugin.regioncommands.commands.Reload;
import net.src_dev.packplugin.regioncommands.commands.RemRegion;
import net.src_dev.packplugin.regioncommands.commands.SetRegion;

public class CommandDistributer extends PackPluginCommandDistributer{
	private RegionCommands regionCommands;
	public CommandDistributer(RegionCommands regionCommands){
		this.regionCommands = regionCommands;
	}
	
	public void distribute(CommandSender sender, String[] args){
		if(args.length == 0){
			new NoArgs(regionCommands, sender).execute();
			return;
		}
		if(args[0].equalsIgnoreCase("help")){
			new Help(regionCommands, sender).execute();
			return;
		}
		if(args[0].equalsIgnoreCase("reload")){
			new Reload(regionCommands, sender).execute();
			return;
		}
		if(args[0].equalsIgnoreCase("setregion")){
			new SetRegion(regionCommands, sender, args).execute();
			return;
		}
		if(args[0].equalsIgnoreCase("remregion")){
			new RemRegion(regionCommands, sender, args).execute();
			return;
		}
		regionCommands.sendMessage(sender, regionCommands.strings().commandNonExistant);
		return;
	}
}
