package net.src_dev.packplugin.regioncommands.commands;

import org.bukkit.command.CommandSender;

import net.src_dev.packplugin.PackPluginCommand;
import net.src_dev.packplugin.regioncommands.RegionCommands;

public class RemRegion extends PackPluginCommand{
	private RegionCommands regionCommands;
	public RemRegion(RegionCommands regionCommands, CommandSender sender, String[] args){
		super(sender, args);
		this.regionCommands = regionCommands;
	}
	
	public void execute(){
		if(!sender.hasPermission(regionCommands.permissions().remRegion)){
			regionCommands.sendMessage(sender, regionCommands.strings().noPermission);
			return;
		}
		if(args.length != 3){
			regionCommands.sendMessage(sender,  regionCommands.strings().invalidArguments);
			return;
		}
		if(!regionCommands.getPack().getConfig().contains("RegionCommands.worlds." + args[1])){
			regionCommands.sendMessage(sender,  regionCommands.strings().worldNonExistant);
			return;
		}
		if(!regionCommands.getPack().getConfig().contains("RegionCommands.worlds." + args[1] + ".regions." + args[2])){
			regionCommands.sendMessage(sender, regionCommands.strings().regionNotInConfig);
			return;
		}
		regionCommands.getPack().getConfig().set("RegionCommands.worlds." + args[1] + ".regions." + args[2], null);
		regionCommands.getPack().saveConfig();
		regionCommands.loadConfigHashMap();
		regionCommands.sendMessage(sender, regionCommands.strings().regionRemoved);
	}
}
