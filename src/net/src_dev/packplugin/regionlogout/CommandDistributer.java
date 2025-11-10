package net.src_dev.packplugin.regionlogout;

import org.bukkit.command.CommandSender;

import net.src_dev.packplugin.PackPluginCommandDistributer;
import net.src_dev.packplugin.regionlogout.commands.Help;
import net.src_dev.packplugin.regionlogout.commands.NoArgs;
import net.src_dev.packplugin.regionlogout.commands.Reload;
import net.src_dev.packplugin.regionlogout.commands.RemRegion;
import net.src_dev.packplugin.regionlogout.commands.SetRegion;

public class CommandDistributer extends PackPluginCommandDistributer{
	private RegionLogout regionLogout;
	public CommandDistributer(RegionLogout regionLogout){
		this.regionLogout = regionLogout;
	}
	
	public void distribute(CommandSender sender, String[] args){
		if(args.length == 0){
			new NoArgs(regionLogout, sender).execute();
			return;
		}
		if(args[0].equalsIgnoreCase("help")){
			new Help(regionLogout, sender).execute();
			return;
		}
		if(args[0].equalsIgnoreCase("reload")){
			new Reload(regionLogout, sender).execute();
			return;
		}
		if(args[0].equalsIgnoreCase("setregion")){
			new SetRegion(regionLogout, sender, args).execute();
			return;
		}
		if(args[0].equalsIgnoreCase("remregion")){
			new RemRegion(regionLogout, sender, args).execute();
			return;
		}
		regionLogout.sendMessage(sender, regionLogout.strings().commandNonExistant);
		return;
	}
}
