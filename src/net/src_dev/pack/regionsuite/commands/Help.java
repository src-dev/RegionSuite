package net.src_dev.pack.regionsuite.commands;

import org.bukkit.command.CommandSender;

import net.src_dev.pack.Pack;
import net.src_dev.pack.PackCommand;
import net.src_dev.pack.regionsuite.Permissions;
import net.src_dev.pack.regionsuite.Strings;

public class Help extends PackCommand{
	public Help(Pack pack, CommandSender sender){
		super(pack, sender);
	}
	
	public void execute(){
		if(!sender.hasPermission(Permissions.help)){
			pack.sendMessage(sender,  Strings.noPermission);
			return;
		}
		for(String s:Strings.help) pack.sendMessage(sender,  s);
	}
}
