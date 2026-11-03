package io.github.schntgaispock.slimehud.command;

import io.github.schntgaispock.slimehud.util.Messages;
import java.util.Collections;
import java.util.Map;
import java.util.UUID;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import io.github.schntgaispock.slimehud.SlimeHUD;
import io.github.schntgaispock.slimehud.waila.PlayerWAILA;
import io.github.schntgaispock.slimehud.waila.WAILAManager;

/**
 * Functionality for the '/slimehud'command
 */
public class SlimeHUDCommandExecutor implements CommandExecutor {

    private static final String PREFIX = "§a§lSlimeHUD§7> ";

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (sender instanceof Player) {
            Player player = (Player) sender;

            if (args.length == 0) {
                sendInfo(player);
                return true;
            }

            UUID uuid = player.getUniqueId();

            switch (args[0]) {
                case "toggle":
                    if (!player.hasPermission("slimehud.togglewaila")) {
                        player.sendMessage(PREFIX + "§c" + Messages.get(player, "command.no-permission", "You don't have permission to toggle your HUD!"));
                        return true;
                    }
                    if (SlimeHUD.getInstance().getConfig().getBoolean("waila.disabled", false)) {
                        player.sendMessage(PREFIX + "§c" + Messages.get(player, "command.disabled", "The HUD is disabled!"));
                        return true;
                    }
                    if (SlimeHUD.getInstance().getConfig().getList("waila.disabled-in", Collections.EMPTY_LIST).contains(player.getWorld().getName())) {
                        player.sendMessage(PREFIX + "§c" + Messages.get(player, "command.disabled-in-world", "The HUD is disabled in this world!"));
                        return true;
                    }
                    boolean wailaOn = SlimeHUD.getInstance().getPlayerData().getBoolean(uuid + ".waila", true);
                    SlimeHUD.getInstance().getPlayerData().set(uuid + ".waila", !wailaOn);

                    Map<UUID, PlayerWAILA> wailas = WAILAManager.getInstance().getWailas();
                    wailas.get(uuid).setPaused(wailaOn);

                    SlimeHUD.getInstance().getPlayerData().save();
                    player.sendMessage(PREFIX + (wailaOn ? "§c" + Messages.get(player, "command.toggled-off", "HUD turned off") : "§a" + Messages.get(player, "command.toggled-on", "HUD turned on")));
                    return true;
            
                default:
                    break;
            }
        }

        return false;
    }

    private void sendInfo(Player player) {
        player.sendMessage(new String[] {
            "",
            "§a§lSlimeHUD §7- §2" + Messages.get(player, "command.version", "Version %version%").replace("%version%", SlimeHUD.getInstance().getDescription().getVersion()),
            "§7------",
            "§a§l" + Messages.get(player, "command.issues", "Bug reports") + " §7- §2https://github.com/Slimefun5/SlimeHUD/issues",
            ""
        });
    }
    
}
