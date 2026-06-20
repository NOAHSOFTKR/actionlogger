package com.kjh9211.actionLogger;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerInteractEvent;

public class PlayerActionListener implements Listener {

    private final ActionLogger plugin;
    private final FileLogger fileLogger;

    public PlayerActionListener(ActionLogger plugin, FileLogger fileLogger) {
        this.plugin = plugin;
        this.fileLogger = fileLogger;
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        if (plugin.getConfig().getBoolean("log-actions.block-break")) {
            Player player = event.getPlayer();
            Block block = event.getBlock();
            fileLogger.log(String.format("Block Break | Player: %s, Block: %s, Location: %s",
                    player.getName(),
                    block.getType(),
                    block.getLocation().toString()));
        }
    }

    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {
        if (plugin.getConfig().getBoolean("log-actions.block-place")) {
            Player player = event.getPlayer();
            Block block = event.getBlock();
            fileLogger.log(String.format("Block Place | Player: %s, Block: %s, Location: %s",
                    player.getName(),
                    block.getType(),
                    block.getLocation().toString()));
        }
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        if (plugin.getConfig().getBoolean("log-actions.chest-open")
                && event.getAction() == Action.RIGHT_CLICK_BLOCK
                && event.getClickedBlock() != null
                && event.getClickedBlock().getType() == Material.CHEST) {
            Player player = event.getPlayer();
            Block block = event.getClickedBlock();
            fileLogger.log(String.format("Chest Open | Player: %s, Location: %s",
                    player.getName(),
                    block.getLocation().toString()));
        }
    }

    @EventHandler
    public void onPlayerCommand(PlayerCommandPreprocessEvent event) {
        if (plugin.getConfig().getBoolean("log-actions.command-use")) {
            Player player = event.getPlayer();
            fileLogger.log(String.format("Command Use | Player: %s, Command: %s",
                    player.getName(),
                    event.getMessage()));
        }
    }
}
