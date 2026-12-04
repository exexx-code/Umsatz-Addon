package de.bemmeutils.holostats.utils;

import de.bemmeutils.holostats.Addon;
import lombok.Getter;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.UUID;
import java.util.function.Consumer;

public class Helper {
    @Getter
    private static final NumberFormat NUMBER_FORMAT = NumberFormat.getNumberInstance(Locale.GERMANY);

    /** Bedrock-Spieler haben oft keine Java-UUID: dann zählt ihr Umsatz unter ihrem Namen. */
    public static String playerKey(String uuid, String playerName) {
        if (uuid != null && !uuid.trim().isEmpty()) return uuid;
        return "name:" + playerName.toLowerCase(Locale.ROOT);
    }

    public static void getPlayerUuidAsync(String playerName, Consumer<UUID> callback, Consumer<Throwable> onError) {
        new Thread(() -> {
            try {
                UUID uuid = Addon.getVelociraptorAPI().getPlayerAPI().getUUIDByPlayerName(playerName);
                callback.accept(uuid);
            } catch (Exception exception) {
                onError.accept(exception);
            }
        }).start();
    }

}
