package net.src_dev.packplugin.regionportals;

import org.bukkit.command.CommandSender;

import net.src_dev.packplugin.PackPluginCommandDistributer;
import net.src_dev.packplugin.regionportals.commands.Help;
import net.src_dev.packplugin.regionportals.commands.NoArgs;
import net.src_dev.packplugin.regionportals.commands.Reload;
import net.src_dev.packplugin.regionportals.commands.RemRegion;
import net.src_dev.packplugin.regionportals.commands.SetRegion;

public class CommandDistributer extends PackPluginCommandDistributer{
	private RegionPortals regionPortals;
	public CommandDistributer(RegionPortals regionPortals){
		this.regionPortals = regionPortals;
	}
	
	public void distribute(CommandSender sender, String[] args){
		if(args.length == 0){
			new NoArgs(regionPortals, sender).execute();
			return;
		}
		if(args[0].equalsIgnoreCase("help")){
			new Help(regionPortals, sender).execute();
			return;
		}
		if(args[0].equalsIgnoreCase("reload")){
			new Reload(regionPortals, sender).execute();
			return;
		}
		if(args[0].equalsIgnoreCase("setregion")){
			new SetRegion(regionPortals, sender, args).execute();
			return;
		}
		if(args[0].equalsIgnoreCase("remregion")){
			new RemRegion(regionPortals, sender, args).execute();
			return;
		}
		regionPortals.sendMessage(sender, regionPortals.strings().commandNonExistant);
		return;
	}
}
