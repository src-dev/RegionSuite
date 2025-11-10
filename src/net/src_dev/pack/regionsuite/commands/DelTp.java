package net.src_dev.pack.regionsuite.commands;

import org.bukkit.command.CommandSender;

import net.src_dev.pack.Pack;
import net.src_dev.pack.PackCommand;
import net.src_dev.pack.regionsuite.Permissions;
import net.src_dev.pack.regionsuite.Strings;

public class DelTp extends PackCommand{	
	public DelTp(Pack pack, CommandSender sender, String[] args){
		super(pack, sender, args);
	}
	
	public void execute(){
		if(!sender.hasPermission(Permissions.delTp)){
			pack.sendMessage(sender, Strings.noPermission);
			return;
		}
		if(args.length != 2){
			pack.sendMessage(sender,  Strings.invalidArguments);
			return;
		}
		if(!pack.getConfig().contains("teleports." + args[1])){
			pack.sendMessage(sender,  Strings.teleportNonExistant);
			return;
		}
		pack.getConfig().set("teleports." + args[1], null);
		pack.saveConfig();
		pack.sendMessage(sender,  Strings.teleportDeleted);
	}
}
