package net.azuredawn.simplytpa.core.command;

import net.labymod.api.client.chat.command.Command;
import net.labymod.api.client.component.Component;
import net.labymod.api.client.component.format.NamedTextColor;
import net.labymod.api.Laby;

public class TpaCommand extends Command {

    public TpaCommand() {
        super("stpa");
    }

    @Override
    public boolean execute(String prefix, String[] arguments) {
        if (arguments.length != 1 || !arguments[0].matches("[A-Za-z0-9_]{1,16}")) {
            this.displayMessage(Component.text("Verwendung: /stpa <Spieler>", NamedTextColor.RED));
            return false;
        }
        Laby.references().chatExecutor().chat("/tpa " + arguments[0]);
        this.displayMessage(Component.text("TPA an " + arguments[0] + " gesendet.", NamedTextColor.GREEN));
        return true;
    }
}
