package net.azuredawn.simplytpa.core;

import net.labymod.api.addon.LabyAddon;
import net.labymod.api.models.addon.annotation.AddonMain;
import net.azuredawn.simplytpa.core.command.TpaCommand;
import net.azuredawn.simplytpa.core.command.TpaHereCommand;

@AddonMain
public class SimplyTpaAddon extends LabyAddon<SimplyTpaConfiguration> {

    @Override
    protected void enable() {
        this.registerSettingCategory();
        this.registerCommand(new TpaCommand());
        this.registerCommand(new TpaHereCommand());
        this.logger().info("Simply TPA enabled.");
    }

    @Override
    protected Class<? extends SimplyTpaConfiguration> configurationClass() {
        return SimplyTpaConfiguration.class;
    }
}
