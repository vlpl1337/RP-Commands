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

public class MeCMD implements CommandExecutor {

	private Main plugin;

	public MeCMD(Main plugin) {
		this.plugin = plugin;
	}

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if (args.length == 0) {
			sender.sendMessage(plugin.cfg.getMsg("Messages.Me.Usage"));
			return false;
		}
		if (args.length >= 1 && sender instanceof Player) {
			String msg = plugin.getAllMsg(args);
			Integer blocks = plugin.cfg.getI("Messages.Me.Blocks");
			Boolean isblocks = !label.startsWith("g");
			String total = plugin.cfg.getMsg("Messages.Me.Action").replace("%nick%", sender.getName())
					.replaceAll("%msg%", msg);
			if (isblocks) {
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
