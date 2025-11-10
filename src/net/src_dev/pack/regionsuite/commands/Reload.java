package net.src_dev.pack.regionsuite.commands;

import org.bukkit.command.CommandSender;

import net.src_dev.pack.Pack;
import net.src_dev.pack.PackCommand;
import net.src_dev.pack.regionsuite.Permissions;
import net.src_dev.pack.regionsuite.Strings;

public class Reload extends PackCommand{	
	public Reload(Pack pack, CommandSender sender){
		super(pack, sender);
	}
	
	public void execute(){
		if(!sender.hasPermission(Permissions.reload)){
			pack.sendMessage(sender, Strings.noPermission);
		}
		pack.reload();
		pack.sendMessage(sender, Strings.reloaded);
	}
}
