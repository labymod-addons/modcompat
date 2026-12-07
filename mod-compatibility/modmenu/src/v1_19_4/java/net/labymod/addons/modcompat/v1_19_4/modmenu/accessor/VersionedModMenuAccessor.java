package net.labymod.addons.modcompat.v1_19_4.modmenu.accessor;

import com.terraformersmc.modmenu.gui.ModsScreen;
import net.labymod.addons.modcompat.acessor.ModMenuAccessor;
import net.labymod.api.client.gui.screen.ScreenInstance;
import net.labymod.api.service.annotation.AutoService;
import net.labymod.v1_19_4.client.gui.screen.VersionedScreenWrapper;
import net.minecraft.client.Minecraft;

@AutoService(value = ModMenuAccessor.class, versionSpecific = true)
public class VersionedModMenuAccessor implements ModMenuAccessor {

  @Override
  public ScreenInstance createScreen() {
    return FACTORY.create(new ModsScreen(Minecraft.getInstance().screen));
  }
}
