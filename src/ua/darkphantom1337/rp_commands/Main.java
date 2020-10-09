/*
 * Плагин сделан в Украине в 2020 году.
 * @author DarkPhantom1337
 * @version 1.0.0
 */
package ua.darkphantom1337.rp_commands;

import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {
	
	public ConfigFile cfg;
	
	public void onEnable() {
		this.getLogger().info("Plugin enabled! / by DarkPhantom1337, 2020");
		cfg = new ConfigFile(this);
		registerCommands();
	}
	
	public void registerCommands() {
		this.getCommand("me").setExecutor(new MeCMD(this));
		this.getCommand("try").setExecutor(new TryCMD(this));
		this.getCommand("do").setExecutor(new DoCMD(this));
		this.getCommand("roll").setExecutor(new RollCMD(this));
		this.getCommand("todo").setExecutor(new ToDoCMD(this));
	}
	
	public String getAllMsg(String[] args) {
		String msg = "";
		for (String s : args)
			msg += s + " ";
		return msg;
	}

}
