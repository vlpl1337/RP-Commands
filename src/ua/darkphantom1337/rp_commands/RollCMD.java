/*
 * Плагин сделан в Украине в 2020 году.
 * @author DarkPhantom1337
 * @version 1.0.0
 */
package ua.darkphantom1337.rp_commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class RollCMD implements CommandExecutor {

	private Main plugin;

	public RollCMD(Main plugin) {
		this.plugin = plugin;
	}

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if (args.length == 0) {
			sender.sendMessage(plugin.cfg.getMsg("Messages.Roll.Usage"));
			return false;
		}
		if (args.length >= 1 && sender instanceof Player) {
			Integer power = (int) (Math.random() * 100), blocks = plugin.cfg.getI("Messages.Roll.Blocks");
			String total = plugin.cfg.getMsg("Messages.Roll.Action").replace("%nick%", sender.getName())
					.replaceAll("%msg%", plugin.getAllMsg(args)).replaceAll("%power%", power.toString() + "%");
			if (!label.startsWith("g")) {
				for (Entity e : ((Player) sender).getNearbyEntities(blocks, blocks, blocks))
					if (e instanceof Player)
						e.sendMessage(total);
				sender.sendMessage(total);
			} else
				Bukkit.getOnlinePlayers().forEach(p -> p.sendMessage(total));
			return true;
		}
		return false;
	}

}
