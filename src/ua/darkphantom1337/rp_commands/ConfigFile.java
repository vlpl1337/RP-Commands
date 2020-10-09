/*
 * Плагин сделан в Украине в 2020 году.
 * @author DarkPhantom1337
 * @version 1.0.0
 */
package ua.darkphantom1337.rp_commands;

import java.io.File;
import java.io.IOException;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

public class ConfigFile {

	private Main plugin;

	public ConfigFile(Main plugin) {
		this.plugin = plugin;
		setupConfigFile();
		if (isSet())
			saveConfigFile();
		else firstFill();
	}

	public FileConfiguration filecfg;
	public File file;

	public void setupConfigFile() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		file = new File(plugin.getDataFolder(), "config.yml");
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException localIOException) {
			}
		}
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public FileConfiguration getConfigFile() {
		return filecfg;
	}

	public void saveConfigFile() {
		try {
			filecfg.save(file);
		} catch (IOException localIOException) {
			plugin.getLogger().fine("File config.yml don`t save!");
		}
	}

	public void reloadConfigFile() {
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public Boolean isSet() {
		return getConfigFile().isSet("RP-Commands");
	}

	public void firstFill() {
		getConfigFile().set("RP-Commands", " File: config.yml || Author: DarkPhantom1337");
		getConfigFile().set("Messages.Me.Action", "§8%nick% §7%msg%");
		getConfigFile().set("Messages.Me.Usage", "§cИспользуйте /mee [Сообщение]");
		getConfigFile().set("Messages.Me.Blocks", 100);
		getConfigFile().set("Messages.Try.Action+", "§8%msg% §7%nick% | §2Удачно");
		getConfigFile().set("Messages.Try.Action-", "§8%msg% §7%nick% | §4Неудачно");
		getConfigFile().set("Messages.Try.Chance", 50);
		getConfigFile().set("Messages.Try.Usage", "§cИспользуйте /try [Попытка]");
		getConfigFile().set("Messages.Try.Blocks", 100);
		getConfigFile().set("Messages.Do.Action", "§8%nick% §1| §7%msg%");
		getConfigFile().set("Messages.Do.Usage", "§cИспользуйте /do [Действие]");
		getConfigFile().set("Messages.Do.Blocks", 100);
		getConfigFile().set("Messages.Roll.Action", "§8%nick% §1| §7%msg% - §a%power%");
		getConfigFile().set("Messages.Roll.Usage", "§cИспользуйте /roll [Сообщение]");
		getConfigFile().set("Messages.Roll.Blocks", 100);
		getConfigFile().set("Messages.ToDo.Action", "§8%nick% §1| §7%msg%");
		getConfigFile().set("Messages.ToDo.Blocks", 100);
		getConfigFile().set("Messages.ToDo.Usage", "§cИспользуйте /todo [Сообщение] [*Действие]");
		saveConfigFile();
	}

	public String getMsg(String path) {
		return getConfigFile().getString(path);
	}
	
	public Integer getI(String path) {
		return getConfigFile().getInt(path);
	}

}
