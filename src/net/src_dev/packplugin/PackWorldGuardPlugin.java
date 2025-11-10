package net.src_dev.packplugin;

import com.sk89q.worldguard.bukkit.WorldGuardPlugin;

import net.src_dev.pack.Pack;

public abstract class PackWorldGuardPlugin extends PackPlugin{
	private WorldGuardPlugin worldGuard;
	public PackWorldGuardPlugin(Pack pack){
		super(pack);
	}
	private void loadWorldGuard(){
		worldGuard = (WorldGuardPlugin) getPack().getServer().getPluginManager().getPlugin("WorldGuard");
	}
	public WorldGuardPlugin getWorldGuard(){
		if(worldGuard == null){
			loadWorldGuard();
		}
		return worldGuard;
	}
}
