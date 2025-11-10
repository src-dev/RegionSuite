package net.src_dev.pack.regionsuite;

import org.bukkit.command.CommandSender;

import net.src_dev.pack.Pack;
import net.src_dev.pack.PackCommandDistributer;
import net.src_dev.pack.regionsuite.commands.DelTp;
import net.src_dev.pack.regionsuite.commands.Help;
import net.src_dev.pack.regionsuite.commands.NoArgs;
import net.src_dev.pack.regionsuite.commands.Reload;
import net.src_dev.pack.regionsuite.commands.SetTp;

public class CommandDistributer extends PackCommandDistributer{	
	public CommandDistributer(Pack pack){
		super(pack);
	}
	public void distribute(CommandSender sender, String args[]){
		if(args.length == 0){
			new NoArgs(pack, sender).execute();
			return;
		}
		if(args[0].equalsIgnoreCase("reload")){
			new Reload(pack, sender).execute();
			return;
		}
		if(args[0].equalsIgnoreCase("help")){
			new Help(pack, sender).execute();
			return;
		}
		if(args[0].equalsIgnoreCase("settp")){
			new SetTp(pack, sender, args).execute();
			return;
		}
		if(args[0].equalsIgnoreCase("deltp")){
			new DelTp(pack, sender, args).execute();
			return;
		}
		pack.sendMessage(sender, Strings.commandNonExistant);
		return;
	}
}
