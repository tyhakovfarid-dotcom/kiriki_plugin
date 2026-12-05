package ru.kiriki;

import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class Kit_Command implements CommandExecutor {

    // Наш "блокнот" для кулдаунов
    private final Map<UUID, Long> cooldowns = new HashMap<>();

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (args.length == 0) {
            sender.sendMessage("§cИспользуй: /kit start или /kit leng"); // заменили player на sender
            return true;
        }

        switch (args[0].toLowerCase()) {
            case "start":
                if (sender instanceof Player player) {
                    // Убрали лишний плюс
                    long timeLeft = (cooldowns.getOrDefault(player.getUniqueId(), 0L) + 300000L) - System.currentTimeMillis();
                    if (timeLeft > 0) {
                        player.sendMessage("Подожди " + (timeLeft / 1000) + " сек.");
                        return true;
                    }
                    cooldowns.put(player.getUniqueId(), System.currentTimeMillis());

                    player.getInventory().addItem(new ItemStack(Material.STONE_SWORD));
                    player.getInventory().addItem(new ItemStack(Material.STONE_PICKAXE));
                    player.getInventory().addItem(new ItemStack(Material.STONE_AXE));
                    player.getInventory().addItem(new ItemStack(Material.COOKED_PORKCHOP, 16));
                    player.getInventory().addItem(new ItemStack(Material.IRON_HELMET));
                    player.getInventory().addItem(new ItemStack(Material.LEATHER_CHESTPLATE));
                    player.getInventory().addItem(new ItemStack(Material.LEATHER_LEGGINGS));
                    player.getInventory().addItem(new ItemStack(Material.IRON_BOOTS));
                    player.sendMessage("§aТы получил свой стартовый кит!");
                    return true;
                }
                break; // Добавили break на случай, если команду ввел не игрок, а консоль

            case "leng":
                if (sender instanceof Player player) {
                    // Поправил время (86400000L = 24 часа)
                    long timeLeft = (cooldowns.getOrDefault(player.getUniqueId(), 0L) + 86400000L) - System.currentTimeMillis();
                    if (timeLeft > 0) {
                        player.sendMessage("Подожди " + (timeLeft / 1000) + " сек.");
                        return true;
                    }
                    cooldowns.put(player.getUniqueId(), System.currentTimeMillis());

                    player.getInventory().addItem(new ItemStack(Material.NETHERITE_SWORD));
                    player.getInventory().addItem(new ItemStack(Material.NETHERITE_PICKAXE));
                    player.getInventory().addItem(new ItemStack(Material.NETHERITE_AXE));
                    player.getInventory().addItem(new ItemStack(Material.GOLDEN_APPLE, 64));
                    player.getInventory().addItem(new ItemStack(Material.NETHERITE_HELMET));
                    player.getInventory().addItem(new ItemStack(Material.NETHERITE_CHESTPLATE));
                    player.getInventory().addItem(new ItemStack(Material.NETHERITE_LEGGINGS));
                    player.getInventory().addItem(new ItemStack(Material.NETHERITE_BOOTS));
                    player.sendMessage("§aТы получил свой незеритовый кит!");
                    return true;
                }
                break;

            default:
                sender.sendMessage("§cНеизвестный кит!"); // заменили player на sender
                break;
        }
        return false;
    }
}