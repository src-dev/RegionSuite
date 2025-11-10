package net.src_dev.pack.regionsuite.commands;

import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import net.src_dev.pack.Pack;
import net.src_dev.pack.PackCommand;
import net.src_dev.pack.regionsuite.Permissions;
import net.src_dev.pack.regionsuite.Strings;

public class SetTp extends PackCommand{	
	public SetTp(Pack pack, CommandSender sender, String[] args){
		super(pack, sender, args);
	}
	
	public void execute(){
		if(!sender.hasPermission(Permissions.setTp)){
			pack.sendMessage(sender, Strings.noPermission);
			return;
		}
		if(!(sender instanceof Player)){
			pack.sendMessage(sender, Strings.cannotBeRunFromConsole);
			return;
		}
		if(args.length != 2){
			pack.sendMessage(sender,  Strings.invalidArguments);
			return;
		}
		Player p = (Player) sender;
		World w = p.getWorld();
		String wn = w.getName();
		Location loc = p.getLocation();
		pack.getConfig().set("teleports." + args[1] + ".world", wn);
		pack.getConfig().set("teleports." + args[1] + ".x", loc.getX());
		pack.getConfig().set("teleports." + args[1] + ".y", loc.getY());
		pack.getConfig().set("teleports." + args[1] + ".z", loc.getZ());
		pack.getConfig().set("teleports." + args[1] + ".pitch", loc.getPitch());
		pack.getConfig().set("teleports." + args[1] + ".yaw", loc.getYaw());
		pack.saveConfig();
		pack.sendMessage(sender,  Strings.teleportSet);
	}
}