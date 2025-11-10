package net.src_dev.pack;

import java.util.List;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public abstract class Pack extends JavaPlugin{
	public List<String> enabledPluginsList;
	private String[] commandLabels;
	private PackCommandDistributer commandDistributer;
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args){
		for(String s:commandLabels){
			if(label.equalsIgnoreCase(s)){
				commandDistributer.distribute(sender, args);
				return true;
			}
		}
		return false;
	}
	public void reload(){
		onDisable();
		onEnable();
	}
	public void logInfo(String s){
		getServer().getLogger().info(s);
	}
	public void sendMessage(CommandSender sender, String s){
		sender.sendMessage(color(s));
	}
	public void sendMessage(Player player, String s) {
        player.sendMessage(color(s));
    }
	public static String color(String s){
		return ChatColor.translateAlternateColorCodes('&', s);
	}
	public String getEnabledPluginsString(){
		if(enabledPluginsList.size() == 0) return "";
		String pluginsString = "";
		for(String s:enabledPluginsList){
			pluginsString += "&c" + s + "&7, ";
		}
		return pluginsString.substring(0, pluginsString.length() - 4);
	}
	public void loadStrings(PackStrings strings){
		strings.loadStrings(getConfig());
	}
	public void setCommandLabels(String[] labels){
		commandLabels = labels;
	}
	public void initializeCommandDistributer(PackCommandDistributer packCommandDistributer){
		commandDistributer = packCommandDistributer;
	}
}
