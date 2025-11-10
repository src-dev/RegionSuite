package net.src_dev.packplugin.regionportals.commands;

import org.bukkit.command.CommandSender;

import net.src_dev.packplugin.PackPluginCommand;
import net.src_dev.packplugin.regionportals.RegionPortals;

public class RemRegion extends PackPluginCommand{
	private RegionPortals regionPortals;
	public RemRegion(RegionPortals regionPortals, CommandSender sender, String[] args){
		super(sender, args);
	}
	
	public void execute(){
		if(!sender.hasPermission(regionPortals.permissions().remRegion)){
			regionPortals.sendMessage(sender, regionPortals.strings().noPermission);
			return;
		}
		if(args.length != 3){
			regionPortals.sendMessage(sender,  regionPortals.strings().invalidArguments);
			return;
		}
		if(!regionPortals.getPack().getConfig().contains("RegionPortals.worlds." + args[1])){
			regionPortals.sendMessage(sender,  regionPortals.strings().worldNonExistant);
			return;
		}
		if(!regionPortals.getPack().getConfig().contains("RegionPortals.worlds." + args[1] + ".regions." + args[2])){
			regionPortals.sendMessage(sender, regionPortals.strings().regionNotInConfig);
			return;
		}
		regionPortals.getPack().getConfig().set("RegionPortals.worlds." + args[1] + ".regions." + args[2], null);
		regionPortals.getPack().saveConfig();
		regionPortals.loadConfigHashMap();
		regionPortals.sendMessage(sender, regionPortals.strings().regionRemoved);
	}
}
