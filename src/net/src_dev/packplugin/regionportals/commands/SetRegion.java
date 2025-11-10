package net.src_dev.packplugin.regionportals.commands;

import org.bukkit.command.CommandSender;

import net.src_dev.packplugin.PackPluginCommand;
import net.src_dev.packplugin.regionportals.RegionPortals;

public class SetRegion extends PackPluginCommand{
	private RegionPortals regionPortals;
	public SetRegion(RegionPortals regionPortals, CommandSender sender, String[] args){
		super(sender, args);
		this.regionPortals = regionPortals;
	}
	
	public void execute(){
		if(!sender.hasPermission(regionPortals.permissions().setRegion)){
			regionPortals.sendMessage(sender, regionPortals.strings().noPermission);
			return;
		}
		if(args.length != 4){
			regionPortals.sendMessage(sender,  regionPortals.strings().invalidArguments);
			return;
		}
		if(!regionPortals.getPack().getConfig().contains("RegionPortals.worlds." + args[1])){
			regionPortals.sendMessage(sender,  regionPortals.strings().worldNonExistant);
			return;
		}
		if(!regionPortals.getPack().getConfig().contains("teleports." + args[3])){
			regionPortals.sendMessage(sender,  regionPortals.strings().teleportNonExistant);
			return;
		}
		regionPortals.getPack().getConfig().set("RegionPortals.worlds." + args[1] + ".regions." + args[2], args[3]);
		regionPortals.getPack().saveConfig();
		regionPortals.loadConfigHashMap();
		regionPortals.sendMessage(sender,  regionPortals.strings().regionSet);
	}
}
