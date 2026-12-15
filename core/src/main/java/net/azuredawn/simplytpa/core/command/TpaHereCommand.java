package net.azuredawn.simplytpa.core.command;

import net.labymod.api.client.chat.command.Command;
import net.labymod.api.client.component.Component;
import net.labymod.api.client.component.format.NamedTextColor;
import net.labymod.api.Laby;

public class TpaHereCommand extends Command {

    public TpaHereCommand() {
        super("stpahere");
    }

    @Override
    public boolean execute(String prefix, String[] arguments) {
        if (arguments.length != 1 || !arguments[0].matches("[A-Za-z0-9_]{1,16}")) {
            this.displayMessage(Component.text("Verwendung: /stpahere <Spieler>", NamedTextColor.RED));
            return false;
        }
        Laby.references().chatExecutor().chat("/tpahere " + arguments[0]);
        this.displayMessage(Component.text("TPAHERE an " + arguments[0] + " gesendet.", NamedTextColor.GREEN));
        return true;
    }
}
