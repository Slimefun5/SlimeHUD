package io.github.schntgaispock.slimehud.util;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

import org.bukkit.entity.Player;

import io.github.schntgaispock.slimehud.SlimeHUD;
import io.github.thebusybiscuit.slimefun5.implementation.Slimefun;

/**
 * Resolves this addon's text for one viewer, from {@code languages/<lang>/messages.yml}.
 *
 * @implNote Colours stay at the call site rather than in the translated value: a translator never edits a colour
 *           code they cannot see the effect of.
 */
public final class Messages {

    private Messages() {}

    @Nonnull
    public static String get(@Nullable Player player, @Nonnull String key, @Nonnull String english) {
        return Slimefun.getAddonMessageService().getMessage(player, SlimeHUD.getInstance(), key, english);
    }
}
