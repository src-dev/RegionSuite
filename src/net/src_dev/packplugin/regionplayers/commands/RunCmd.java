package net.src_dev.packplugin.regionplayers.commands;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

import com.sk89q.worldguard.protection.regions.ProtectedRegion;

import net.src_dev.packplugin.PackPluginCommand;
import net.src_dev.packplugin.regionplayers.RegionPlayers;

public class RunCmd extends PackPluginCommand{
	private RegionPlayers regionPlayers;
	private World world;
    private ProtectedRegion region;
    private List<Entity> entities;
    private List<Player> players;
    private List<Player> playersInRegion;
    private Player player;
    private String cmd;
	public RunCmd(RegionPlayers regionPlayers, CommandSender sender, String[] args){
		super(sender, args);
		this.regionPlayers = regionPlayers;
	}
	public void execute(){
		if(!sender.hasPermission(regionPlayers.permissions().runCmd)){
			regionPlayers.sendMessage(sender, regionPlayers.strings().noPermission);
			return;
		}
		if(args.length < 4){
			regionPlayers.sendMessage(sender,  regionPlayers.strings().invalidArguments);
			return;
		}
		try{
			world = regionPlayers.getPack().getServer().getWorld(args[1]);
		}catch(Exception e){
			regionPlayers.sendMessage(sender, regionPlayers.strings().worldNonExistant);
			return;
		}
		try{
			region = regionPlayers.getWorldGuard().getRegionManager(world).getRegion(args[2]);
		}catch(Exception e){
			regionPlayers.sendMessage(sender, regionPlayers.strings().regionNonExistant);
			return;
		}
		entities = world.getEntities();
		players = new ArrayList<Player>();
		playersInRegion = new ArrayList<Player>();
		for(Entity e:entities){
			try{
				player = (Player) e;
				players.add(player);
			}catch(Exception e1){}
		}
		for(Player p:players){
			if(region.contains(p.getLocation().getBlockX(), p.getLocation().getBlockY(), p.getLocation().getBlockZ())){
				playersInRegion.add(p);
			}
		}
		if(playersInRegion.size() == 0){
			regionPlayers.sendMessage(sender, regionPlayers.strings().regionEmpty);
			return;
		}
		cmd = compileCmd(args);
		for(Player p:playersInRegion){
			regionPlayers.getPack().getServer().dispatchCommand(regionPlayers.getPack().getServer().getConsoleSender(), cmd.replace("%player", p.getName()));
		}
		regionPlayers.sendMessage(sender, regionPlayers.strings().commandRun);
	}
	private String compileCmd(String[] args){
		String builder = "";
		int count = 0;
		for(String s:args){
			if(count > 2 && count < args.length){
				builder += s + " ";
			}
			count++;
		}
		return builder.trim();
	}
}
