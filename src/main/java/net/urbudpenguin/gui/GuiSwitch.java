package net.minecraft.client.gui;

import net.minecraft.client.resources.I18n;
import net.minecraft.util.IChatComponent;
import net.lax1dude.eaglercraft.v1_8.EagRuntime;
import net.lax1dude.eaglercraft.v1_8.EagUtils;

public class GuiSwitch extends GuiScreen {
    private String title;
    private String message;

    public GuiSwitch(String title, String message) {
        this.title = "";
        //this.message = "Connecting to Mod Host, Please Wait...";
    }

    public GuiSwitch(){}

    @Override
    public void initGui() {
        this.buttonList.add(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 120 + 12, 
        I18n.format("§a§lYes")));
    }

    @Override
    protected void actionPerformed(GuiButton button) {
        if (button.id == 0) {
            EagRuntime.openLink("https://eaglercraftz.pages.dev/javascript/builds/0.0.7");
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, this.title, this.width / 2, this.height / 2 - 50, 0xFFFFFF);
        this.drawCenteredString(this.fontRendererObj, "§cWould you like to switch to 0.0.7?", this.width / 2, this.height / 2 - 30, 0xFF0000);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }
}