package net.src_dev.packplugin.regionlogout.commands;

import org.bukkit.command.CommandSender;

import net.src_dev.packplugin.PackPluginCommand;
import net.src_dev.packplugin.regionlogout.RegionLogout;

public class RemRegion extends PackPluginCommand{
	private RegionLogout regionLogout;
	public RemRegion(RegionLogout regionLogout, CommandSender sender, String[] args){
		super(sender, args);
		this.regionLogout = regionLogout;
	}
	
	public void execute(){
		if(!sender.hasPermission(regionLogout.permissions().remRegion)){
			regionLogout.sendMessage(sender, regionLogout.strings().noPermission);
			return;
		}
		if(args.length != 3){
			regionLogout.sendMessage(sender,  regionLogout.strings().invalidArguments);
			return;
		}
		if(!regionLogout.getPack().getConfig().contains("RegionLogout.worlds." + args[1])){
			regionLogout.sendMessage(sender,  regionLogout.strings().worldNonExistant);
			return;
		}
		if(!regionLogout.getPack().getConfig().contains("RegionLogout.worlds." + args[1] + ".regions." + args[2])){
			regionLogout.sendMessage(sender, regionLogout.strings().regionNotInConfig);
			return;
		}
		regionLogout.getPack().getConfig().set("RegionLogout.worlds." + args[1] + ".regions." + args[2], null);
		regionLogout.getPack().saveConfig();
		regionLogout.sendMessage(sender, regionLogout.strings().regionRemoved);
	}
}
