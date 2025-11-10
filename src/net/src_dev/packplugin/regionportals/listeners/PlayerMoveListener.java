package net.src_dev.packplugin.regionportals.listeners;

import java.util.HashMap;

import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerMoveEvent;

import com.sk89q.worldguard.protection.regions.ProtectedRegion;

import net.src_dev.packplugin.PackPluginListener;
import net.src_dev.packplugin.regionportals.RegionPortals;

public class PlayerMoveListener extends PackPluginListener{
	private RegionPortals regionPortals;
	private Player p;
	private World w;
	private String wn;
	private String regionTeleport;
	private Location pl;
	private Location configLocation;
	private HashMap<String, String> regionsHashMap;
	public PlayerMoveListener(RegionPortals regionPortals){
		this.regionPortals = regionPortals;
	}
	
	@EventHandler(priority = EventPriority.NORMAL)
	public void onPlayerMoveEvent(PlayerMoveEvent e){
		if(!e.isCancelled()){
			p = e.getPlayer();
			w = p.getWorld();
			wn = w.getName();
			if(!regionPortals.configHashMap.containsKey(wn)){
				return;
			}
			pl = p.getLocation();
			regionsHashMap = regionPortals.configHashMap.get(wn);
			for(ProtectedRegion r:regionPortals.getWorldGuard().getRegionManager(w).getApplicableRegions(pl)){
				if(!regionsHashMap.containsKey(r.getId())){
					continue;
				}
				if(r.contains(pl.getBlockX(), pl.getBlockY(), pl.getBlockZ())){
					regionTeleport = regionsHashMap.get(r.getId());
					configLocation = new Location(
							regionPortals.getPack().getServer().getWorld(regionPortals.getPack().getConfig().getString("teleports." + regionTeleport + ".world")), 
							regionPortals.getPack().getConfig().getDouble("teleports." + regionTeleport + ".x"), 
							regionPortals.getPack().getConfig().getDouble("teleports." + regionTeleport + ".y"), 
							regionPortals.getPack().getConfig().getDouble("teleports." + regionTeleport + ".z")
					);
					configLocation.setPitch((float) regionPortals.getPack().getConfig().getDouble("teleports." + regionTeleport + ".pitch"));
					configLocation.setYaw((float) regionPortals.getPack().getConfig().getDouble("teleports." + regionTeleport + ".yaw"));
					p.teleport(configLocation);
					break;
				}
			}
		}
	}
}
