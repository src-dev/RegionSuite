package net.src_dev.packplugin.regionlogout.listeners;

import java.util.Set;

import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerQuitEvent;

import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;

import net.src_dev.packplugin.PackPluginListener;
import net.src_dev.packplugin.regionlogout.RegionLogout;

public class PlayerLogoutListener extends PackPluginListener{
	private RegionLogout regionLogout;
	private Player p;
	private ApplicableRegionSet regionSet;
	private World w;
	private String wn;
	private Set<String> configSet;
	private String rid;
	private Location configLocation;
	private String regionTeleport;
	
	public PlayerLogoutListener(RegionLogout regionLogout){
		this.regionLogout = regionLogout;
	}
	
	@EventHandler(priority = EventPriority.NORMAL)
	public void onPlayerLogoutEvent(PlayerQuitEvent e){
		p = e.getPlayer();
		w = p.getWorld();
		wn = w.getName();
		regionSet = regionLogout.getWorldGuard().getRegionManager(w).getApplicableRegions(p.getLocation());
		try{
			configSet = regionLogout.getPack().getConfig().getConfigurationSection("RegionLogout.worlds." + wn + ".regions").getKeys(false);
		}catch(NullPointerException e1){
			return;
		}
		for(ProtectedRegion region:regionSet){
			rid = region.getId();
			if(configSet.contains(rid)){
				regionTeleport = regionLogout.getPack().getConfig().getString("RegionLogout.worlds." + wn + ".regions." + rid);
				configLocation = new Location(
						regionLogout.getPack().getServer().getWorld(regionLogout.getPack().getConfig().getString("teleports." + regionTeleport + ".world")), 
						regionLogout.getPack().getConfig().getDouble("teleports." + regionTeleport + ".x"), 
						regionLogout.getPack().getConfig().getDouble("teleports." + regionTeleport + ".y"), 
						regionLogout.getPack().getConfig().getDouble("teleports." + regionTeleport + ".z")
				);
				configLocation.setPitch((float) regionLogout.getPack().getConfig().getDouble("teleports." + regionTeleport + ".pitch"));
				configLocation.setYaw((float) regionLogout.getPack().getConfig().getDouble("teleports." + regionTeleport + ".yaw"));
				p.teleport(configLocation);
				break;
			}
		}
	}
}
