package io.github.schntgaispock.slimehud;

import java.util.logging.Level;

import org.bstats.bukkit.Metrics;
import org.bstats.charts.SimplePie;
import org.bukkit.Bukkit;

import io.github.mooy1.infinitylib.core.AbstractAddon;
import io.github.mooy1.infinitylib.core.AddonConfig;
import io.github.schntgaispock.slimehud.command.CommandManager;
import io.github.schntgaispock.slimehud.placeholder.PlaceholderManager;
import io.github.schntgaispock.slimehud.waila.HudController;
import io.github.schntgaispock.slimehud.waila.WAILAManager;
import io.github.thebusybiscuit.slimefun5.implementation.Slimefun;

public class SlimeHUD extends AbstractAddon {

    private static final int BSTATS_ID = 15883;

    AddonConfig playerData;
    static SlimeHUD instance;
    private HudController hudController;

    public SlimeHUD() {
        super("Slimefun5", "SlimeHUD", "main", "options.auto-update");
    }

    @Override
    public void enable() {
        if (!RequiredSlimefun.isPresent()) {
            RequiredSlimefun.disable(this);
            return;
        }

        instance = this;

        if (!hasBossBars()) {
            log(Level.SEVERE, "SlimeHUD needs Minecraft 1.9 or above: older versions have no boss bar or action bar to show its HUD on");
            Bukkit.getPluginManager().disablePlugin(this);
            return;
        }

        if (addonMetricsEnabled()) {
            Metrics metrics = new Metrics(this, BSTATS_ID);
            metrics.addCustomChart(new SimplePie("disabled", () -> String.valueOf(getConfig().getBoolean("waila.disabled"))));
            metrics.addCustomChart(new SimplePie("waila_location", () -> getConfig().getString("waila.location")));
        }

        playerData = new AddonConfig("player.yml");

        WAILAManager.setup();
        CommandManager.setup();
        PlaceholderManager.setup();
        hudController = new HudController();

        Slimefun.getAddonMessageService().registerTranslations(this);
    }

    @Override
    public void disable() {
        if (playerData != null) {
            playerData.save();
        }
        instance = null;
    }

    /**
     * @implNote Checked by name before any class of the HUD loads, since those name the boss bar types in their
     *           fields and would fail to load on 1.8.
     */
    private static boolean hasBossBars() {
        try {
            Class.forName("org.bukkit.boss.BossBar");
            return true;
        } catch (ClassNotFoundException absent) {
            return false;
        }
    }

    /** Core reports every addon's metrics itself unless the server sets {@code metrics.disable-addon-metrics} to false. */
    private static boolean addonMetricsEnabled() {
        return Slimefun.getCfg().contains("metrics.disable-addon-metrics") && !Slimefun.getCfg().getBoolean("metrics.disable-addon-metrics");
    }

    public static HudController getHudController() {
        return instance.hudController;
    }

    public AddonConfig getPlayerData() {
        return playerData;
    }

    public static SlimeHUD getInstance() {
        return instance;
    }
}
