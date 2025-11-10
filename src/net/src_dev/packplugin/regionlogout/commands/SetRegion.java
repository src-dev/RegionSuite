package net.src_dev.packplugin.regionlogout.commands;

import org.bukkit.command.CommandSender;

import net.src_dev.packplugin.PackPluginCommand;
import net.src_dev.packplugin.regionlogout.RegionLogout;

public class SetRegion extends PackPluginCommand{
	private RegionLogout regionLogout;
	public SetRegion(RegionLogout regionLogout, CommandSender sender, String[] args){
		super(sender, args);
		this.regionLogout = regionLogout;
	}
	
	public void execute(){
		if(!sender.hasPermission(regionLogout.permissions().setRegion)){
			regionLogout.sendMessage(sender, regionLogout.strings().noPermission);
			return;
		}
		if(args.length != 4){
			regionLogout.sendMessage(sender,  regionLogout.strings().invalidArguments);
			return;
		}
		if(!regionLogout.getPack().getConfig().contains("RegionLogout.worlds." + args[1])){
			regionLogout.sendMessage(sender,  regionLogout.strings().worldNonExistant);
			return;
		}
		if(!regionLogout.getPack().getConfig().contains("teleports." + args[3])){
			regionLogout.sendMessage(sender,  regionLogout.strings().teleportNonExistant);
			return;
		}
		regionLogout.getPack().getConfig().set("RegionLogout.worlds." + args[1] + ".regions." + args[2], args[3]);
		regionLogout.getPack().saveConfig();
		regionLogout.sendMessage(sender,  regionLogout.strings().regionSet);
	}
}
