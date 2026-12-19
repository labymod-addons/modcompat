package net.labymod.addons.modcompat.v26_4_1.modmenu.acessor;

import com.terraformersmc.modmenu.gui.ModsScreen;
import net.labymod.addons.modcompat.acessor.ModMenuAccessor;
import net.labymod.api.client.gui.screen.ScreenInstance;
import net.labymod.api.service.annotation.AutoService;
import net.minecraft.client.Minecraft;

@AutoService(value = ModMenuAccessor.class, versionSpecific = true)
public class VersionedModMenuAccessor implements ModMenuAccessor {

  @Override
  public ScreenInstance createScreen() {
    return FACTORY.create(new ModsScreen(Minecraft.getInstance().gui.screen()));
  }
}
