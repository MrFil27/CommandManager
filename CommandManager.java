package net.endlesshorizons.parkourplus.manager;

import net.endlesshorizons.parkourplus.ParkourPlus;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.PluginCommand;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.TabExecutor;

import java.util.HashMap;
import java.util.Map;

public class CommandManager {

    private final ParkourPlus plugin;
    private final Map<String, CommandExecutor> commands;

    public CommandManager(ParkourPlus plugin){
        this.plugin = plugin;
        this.commands = new HashMap<>();
    }

    public void registerCommand(String commandName, CommandExecutor executor){
        registerCommand(commandName, executor, null);
    }

    public void registerCommand(String commandName, TabExecutor tabExecutor){
        registerCommand(commandName, tabExecutor, null);
    }

    public void registerCommand(String commandName, CommandExecutor executor, TabCompleter tabCompleter){
        try{
            PluginCommand command = plugin.getCommand(commandName);
            if(command == null){
                plugin.getLogger().warning("Command '" + commandName + "' not defined in plugin.yml.");
                return;
            }

            command.setExecutor(executor);
            if(tabCompleter != null) command.setTabCompleter(tabCompleter);

            commands.put(commandName, executor);
        }catch(Exception e){
            plugin.getLogger().warning("Error registering command: " + commandName + " -> " + e.getMessage());
            e.printStackTrace();
        }
    }

    public CommandExecutor getCommandExecutor(String commandName){
        return commands.get(commandName);
    }

}
