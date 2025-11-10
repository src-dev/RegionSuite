package net.src_dev.packplugin.regionplayers.commands;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

import com.sk89q.worldguard.protection.regions.ProtectedRegion;

import net.src_dev.packplugin.PackPluginCommand;
import net.src_dev.packplugin.regionplayers.RegionPlayers;

public class TpAll extends PackPluginCommand{	
	private RegionPlayers regionPlayers;
	private World world;
    private ProtectedRegion region;
    private List<Entity> entities;
    private List<Player> players;
    private List<Player> playersInRegion;
    private Player player;
    private Location configLocation;
	
	public TpAll(RegionPlayers regionPlayers, CommandSender sender, String[] args){
		super(sender, args);
		this.regionPlayers = regionPlayers;
	}
	
	public void execute(){
		if(!sender.hasPermission(regionPlayers.permissions().tpAll)){
			regionPlayers.sendMessage(sender, regionPlayers.strings().noPermission);
			return;
		}
		if(args.length != 4){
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
		if(!regionPlayers.getPack().getConfig().contains("teleports." + args[3])){
			regionPlayers.sendMessage(sender,  regionPlayers.strings().teleportNonExistant);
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
		configLocation = new Location(
				regionPlayers.getPack().getServer().getWorld(regionPlayers.getPack().getConfig().getString("teleports." + args[3] + ".world")), 
				regionPlayers.getPack().getConfig().getDouble("teleports." + args[3] + ".x"), 
				regionPlayers.getPack().getConfig().getDouble("teleports." + args[3] + ".y"), 
				regionPlayers.getPack().getConfig().getDouble("teleports." + args[3] + ".z")
		);
		configLocation.setPitch((float) regionPlayers.getPack().getConfig().getDouble("teleports." + args[3] + ".pitch"));
		configLocation.setYaw((float) regionPlayers.getPack().getConfig().getDouble("teleports." + args[3] + ".yaw"));
		for(Player p:playersInRegion) p.teleport(configLocation);
		regionPlayers.sendMessage(sender, regionPlayers.strings().playersTeleported);
	}
}
