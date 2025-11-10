package net.src_dev.packplugin.regioncommands.listeners;

import java.util.HashMap;
import java.util.List;

import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;

import com.mewin.WGRegionEvents.events.RegionEnterEvent;

import net.src_dev.packplugin.PackPluginListener;
import net.src_dev.packplugin.regioncommands.RegionCommands;

public class PlayerEnterRegionListener extends PackPluginListener{
	private RegionCommands regionCommands;
	private Player p;
	private World w;
	private String wn;
	private HashMap<String, String> regionsHashMap;
	private String rid;
	private String regionCommandList;
	private List<String> commandList;
	private CommandSender sender;
	private String cmd;
	public PlayerEnterRegionListener(RegionCommands regionCommands){
		this.regionCommands = regionCommands;
	}
	
	@EventHandler(priority = EventPriority.NORMAL)
	public void onPlayerEnterRegionEvent(RegionEnterEvent e){
		if(!e.isCancelled()){
			p = e.getPlayer();
			w = p.getWorld();
			wn = w.getName();
			if(!regionCommands.configHashMap.containsKey(wn)){
				return;
			}
			regionsHashMap = regionCommands.configHashMap.get(wn);
			rid = e.getRegion().getId();
			if(!regionsHashMap.containsKey(rid)){
				return;
			}
			regionCommandList = regionsHashMap.get(rid);
			commandList = regionCommands.commandListsHashMap.get(regionCommandList);
			for(String s:commandList){
				sender = getSender(s, p);
				cmd = trimCommand(s);
				regionCommands.getPack().getServer().dispatchCommand(sender, cmd.replace("%player", p.getName()));
			}
		}
	}
	public String trimCommand(String s){
		return s.substring(1);
		
	}
	public CommandSender getSender(String s, Player p){
		char indicator = s.charAt(0);
		if(indicator == '#'){
			return regionCommands.getPack().getServer().getConsoleSender();
		}
		if(indicator == '/'){
			return p;
		}
		return p;
	}
}
