package top.vulpine.safeMine.listener;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockDamageEvent;
import top.vulpine.safeMine.SafeMine;

import java.util.List;
import java.util.Map;

public class MainListener implements Listener {

    private final SafeMine plugin;

    public MainListener(SafeMine plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onBlockDamage(BlockDamageEvent event) {

        Block block = event.getBlock();
        Block adjacent = null;

        boolean found = false;

        for (int dx = -1; dx <= 1 && !found; dx++) {

            for (int dy = -1; dy <= 1 && !found; dy++) {

                for (int dz = -1; dz <= 1 && !found; dz++) {

                    if (dx == 0 && dy == 0 && dz == 0) continue;

                    adjacent = block.getRelative(dx, dy, dz);

                    Material m = adjacent.getType();
                    List<String> blockNames = plugin.getConfig().getStringList("blocks");
                    if (blockNames.contains(m.name())) {
                        found = true;
                    }

                }

            }

        }

        if (found) {
            plugin.getActionParser().executeActions(
                    plugin.getConfig().getStringList("actions"),
                    event.getPlayer(),
                    0,
                    Map.of("%block%", adjacent.getType().name())
            );
        }

    }

}
