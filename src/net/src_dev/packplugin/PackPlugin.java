package net.src_dev.packplugin;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;

import net.src_dev.pack.Pack;

public abstract class PackPlugin{
	private Pack pack;
	private String[] commandLabels;
    private PackPluginCommandDistributer packPluginCommandDistributer;
    private PackPluginPermissions packPluginPermissions;
    private PackPluginStrings packPluginStrings;
	public PackPlugin(Pack pack){
		this.pack = pack;		
	}
	public abstract void onEnable();
	public abstract void onDisable();
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args){
		for(String s:commandLabels){
			if(label.equalsIgnoreCase(s)){
				packPluginCommandDistributer.distribute(sender, args);
				return true;
			}
		}
		return false;
	}
	public abstract void reload();
	public void setCommandLabels(String[] labels){
		commandLabels = labels;
	}
	public void logInfo(String s){
		pack.getServer().getLogger().info(s);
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
	public Pack getPack(){
		return pack;
	}
	public void reloadConfig(){
		pack.reloadConfig();
	}
	public void loadStrings(){
		packPluginStrings.loadStrings(pack.getConfig());
	}
	public void registerEvents(Listener listener){
		pack.getServer().getPluginManager().registerEvents(listener, pack);
	}
	protected void initializeCommandDistributer(PackPluginCommandDistributer packPluginCommandDistributer){
		this.packPluginCommandDistributer= packPluginCommandDistributer;
	}
	protected void initializePermissions(PackPluginPermissions packPluginPermissions){
		this.packPluginPermissions = packPluginPermissions;
	}
	protected void initializeStrings(PackPluginStrings packPluginStrings){
		this.packPluginStrings = packPluginStrings;
	}
	protected PackPluginPermissions getPermissions(){
		return packPluginPermissions;
	}
	protected PackPluginStrings getStrings(){
		return packPluginStrings;
	}
	public abstract PackPluginPermissions permissions();
	public abstract PackPluginStrings strings();
}
