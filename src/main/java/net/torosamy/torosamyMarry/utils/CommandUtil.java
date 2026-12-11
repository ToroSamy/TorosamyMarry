package net.torosamy.torosamyMarry.utils;

import net.torosamy.torosamyCore.commands.CommandManager;
import net.torosamy.torosamyMarry.TorosamyMarry;
import net.torosamy.torosamyMarry.commands.AdminCommands;
import net.torosamy.torosamyMarry.commands.MarryCommands;
import net.torosamy.torosamyMarry.commands.RequestCommands;

public class CommandUtil {
    private static final CommandManager commandManager = new CommandManager(TorosamyMarry.getInstance());
    
    public static final AdminCommands ADMIN_COMMANDS = new AdminCommands();
    public static final RequestCommands REQUEST_COMMANDS = new RequestCommands();
    public static final MarryCommands MARRY_COMMANDS = new MarryCommands();

    public static void registerCommand() {
        commandManager.annotationParser.parse(ADMIN_COMMANDS);
        commandManager.annotationParser.parse(REQUEST_COMMANDS);
        commandManager.annotationParser.parse(MARRY_COMMANDS);
    }
}
