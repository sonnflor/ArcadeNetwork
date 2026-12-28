package de.FloS1211.de.RotStein20.arcadeNetwork.serverStructure;

import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import de.FloS1211.de.RotStein20.arcadeNetwork.ArcadeNetwork;
import org.bukkit.Bukkit;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

public class ProxyManager {
  private static final Map<Integer, String> portToNameMap = new HashMap<>();

  public static void loadServers(FileConfiguration config) {
    portToNameMap.clear();
    ConfigurationSection serversSection = config.getConfigurationSection("servers");

    if (serversSection == null) return;

    for (String key : serversSection.getKeys(false)) {
      int port = serversSection.getInt(key + ".port");
      String name = serversSection.getString(key + ".name");

      if (port != 0 && name != null) {
        portToNameMap.put(port, name);
      }
    }
  }

  // Deine gewünschte Funktion: Port -> Servername
  public static String getServerName() {
    return portToNameMap.getOrDefault(Bukkit.getPort(), "Unbekannter Server");
  }

  public static void teleportToServer(Player player, String server) {
    ByteArrayDataOutput out = ByteStreams.newDataOutput();
    out.writeUTF("Connect");
    out.writeUTF(server);
    player.sendPluginMessage(ArcadeNetwork.getInstance(), "BungeeCord", out.toByteArray());
  }
}
