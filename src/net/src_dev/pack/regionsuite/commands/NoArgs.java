package net.src_dev.pack.regionsuite.commands;

import org.bukkit.command.CommandSender;

import net.src_dev.pack.Pack;
import net.src_dev.pack.PackCommand;
import net.src_dev.pack.regionsuite.Strings;

public class NoArgs extends PackCommand{
	
	public NoArgs(Pack pack, CommandSender sender){
		super(pack, sender);
	}
	
	public void execute(){
		for(String s:Strings.info) pack.sendMessage(sender, s.replace("%enabledPlugins", pack.getEnabledPluginsString()).replace("%version", Strings.version));
	}
}
