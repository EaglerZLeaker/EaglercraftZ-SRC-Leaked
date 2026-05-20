package net.minecraft.client.gui.inventory;

import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.inventory.ContainerSmithing;
import net.lax1dude.eaglercraft.v1_8.opengl.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.lax1dude.eaglercraft.v1_8.netty.Unpooled;
import net.lax1dude.eaglercraft.v1_8.Keyboard;
import net.lax1dude.eaglercraft.v1_8.minecraft.EnumInputEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.inventory.Container;
import net.minecraft.client.inventory.ContainerSmithing;
import net.minecraft.inventory.ICrafting;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;

public class GuiSmithing extends GuiContainer {
	private static final ResourceLocation SMITHING_GUI_TEXTURE = new ResourceLocation(
			"textures/gui/container/smithing.png");

	//public GuiSmithing(InventoryPlayer inventoryplayer) {
	public GuiSmithing(InventoryPlayer inventoryplayer, World worldIn) {
//		super(new ContainerSmithing(inventoryIn, worldIn, Minecraft.getMinecraft().thePlayer));
		super(new ContainerSmithing(inventoryplayer));
//		this.playerInventory = inventoryIn;
		this.xSize = 176;
		this.ySize = 166;
	}

	public void initGui() {
		super.initGui();
		Keyboard.enableRepeatEvents(true);
		int i = (this.width - this.xSize) / 2;
		int j = (this.height - this.ySize) / 2;
//		this.nameField = new GuiTextField(0, this.fontRendererObj, i + 62, j + 24, 103, 12);
//		this.nameField.setTextColor(-1);
//		this.nameField.setDisabledTextColour(-1);
//		this.nameField.setEnableBackgroundDrawing(false);
//		this.nameField.setMaxStringLength(30);
//		this.inventorySlots.removeCraftingFromCrafters(this);
//		this.inventorySlots.onCraftGuiOpened(this);
	}

	//public GuiSmithing(InventoryPlayer playerInv, World worldIn, BlockPos blockPosition) {
		//super(new ContainerSmithing(Inventoryplayer));
		//this.xSize = 176;
		//this.ySize = 166;
	//}

	@Override
	protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
		this.mc.getTextureManager().bindTexture(SMITHING_GUI_TEXTURE);
		int k = (this.width - this.xSize) / 2;
		int l = (this.height - this.ySize) / 2;
		this.drawTexturedModalRect(k, l, 0, 0, this.xSize, this.ySize);

		if ((this.inventorySlots.getSlot(0).getHasStack() || this.inventorySlots.getSlot(1).getHasStack())
				&& !((ContainerSmithing) this.inventorySlots).isCraftingValid()) {
			this.drawTexturedModalRect(k + 99, l + 45, 176, 0, 28, 21);
		}
	}

	@Override
	protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
		String text = "Upgrade Gear";
		this.fontRendererObj.drawString(text, ((this.xSize - this.fontRendererObj.getStringWidth(text)) / 2) + 7, 18,
				0xFFFFFF);
	}
}