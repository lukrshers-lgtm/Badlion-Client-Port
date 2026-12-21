package com.lukrshers.badlionport;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.input.Keyboard;

@Mod(
    modid = BadlionPort.MOD_ID,
    name = "Badlion Client Port",
    version = "0.2.0",
    acceptedMinecraftVersions = "[1.8.9]",
    clientSideOnly = true
)
@SideOnly(Side.CLIENT)
public class BadlionPort {
    public static final String MOD_ID = "badlionport";
    private static final KeyBinding OPEN_MENU =
        new KeyBinding("Open Badlion Port menu", Keyboard.KEY_RSHIFT, "Badlion Client Port");

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        ClientRegistry.registerKeyBinding(OPEN_MENU);
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(this);
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(new BadlionHud());
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        Minecraft mc = Minecraft.getMinecraft();
        if (mc.thePlayer != null && mc.currentScreen == null && OPEN_MENU.isPressed()) {
            mc.displayGuiScreen(new BadlionMenuScreen());
        }
    }
}
