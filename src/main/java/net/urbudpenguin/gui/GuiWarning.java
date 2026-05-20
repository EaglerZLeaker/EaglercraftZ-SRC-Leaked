package net.urbudpenguin.gui;

import net.urbudpenguin.gui.*;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.IChatComponent;
import net.lax1dude.eaglercraft.v1_8.profile.*;
import net.minecraft.client.gui.*;

public class GuiWarning extends GuiScreen {
    private String title;
    private String message;

    public GuiWarning(String title, String message) {
        this.title = "";
        //this.message = "§l§cWARNING: §r§ePlease note that you are violating Minecrafts's EULA and Microsoft's Terms Of Service. §cDo you wish to proceed?";
    }

    public GuiWarning(){}

    @Override
    public void initGui() {
        //this.buttonList.add(new GuiButton(6, this.width / 2 - 100, this.height / 6 + 168,
        //I18n.format("gui.done", new Object[0])));
        //this.buttonList.add(optButton = new GuiButton(1, this.width / 2 - 100, this.height / 6 + 108, I18n.format("§a§lYes") + I18n.format(enableState ? "§c§lAre you sure?" : "gui.no")));
        GuiButton test1Button = new GuiButton(1, this.width / 2 - 100, this.height / 6 + 108, "§a§lYes");
        test1Button.enabled = true; // Disable the button
        this.buttonList.add(test1Button);
        GuiButton test2Button = new GuiButton(2, this.width / 2 - 100, this.height / 6 + 138, "§c§lNo");
        test2Button.enabled = true; // Disable the button
        this.buttonList.add(test2Button);
    }

    @Override
    protected void actionPerformed(GuiButton button) {
        if (button.id == 1) {
            this.mc.displayGuiScreen(new GuiScreenEditProfile(this));
        }
        if (button.id == 2) {
            this.mc.displayGuiScreen(new GuiSwitch());
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawDefaultBackground();
        //this.drawCenteredString(this.fontRendererObj, this.title, this.width / 2, this.height / 2 - 50, 0xFFFFFF);
        //this.drawCenteredString(this.fontRendererObj, "§c§lWARNING: §r§ePlease note that you are violating Minecraft's EULA and Microsoft's Terms Of Service. §cDo you wish to proceed?", this.width / 2, this.height / 2 - 30, 0xFF0000);
        this.drawCenteredString(this.fontRendererObj, I18n.format("§c§lWARNING"), this.width / 2, 50, 0xFF4444);
		this.drawCenteredString(this.fontRendererObj, I18n.format("§r§eThis build is a complete rewrite."), this.width / 2, 70, 16777215);
		this.drawCenteredString(this.fontRendererObj, I18n.format("§r§eThis version does not support builds 0.0.7 or below."), this.width / 2, 82, 16777215);
		this.drawCenteredString(this.fontRendererObj, I18n.format("§r§ePlease note that your worlds may be corrupted or"), this.width / 2, 94, 16777215);
        this.drawCenteredString(this.fontRendererObj, I18n.format("§r§emay crash when loading into a world."), this.width / 2, 106, 16777215);
        this.drawCenteredString(this.fontRendererObj, I18n.format("§cDo you wish to proceed?"), this.width / 2, 118, 16777215);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }
}