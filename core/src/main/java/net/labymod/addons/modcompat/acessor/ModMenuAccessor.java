package net.labymod.addons.modcompat.acessor;

import net.labymod.api.Laby;
import net.labymod.api.client.gui.screen.ScreenInstance;
import net.labymod.api.client.gui.screen.ScreenWrapper;
import org.jetbrains.annotations.Nullable;

// TODO: It should be possible that this class is in the mod-compatibility module
public interface ModMenuAccessor {

  ScreenWrapper.Factory FACTORY = Laby.references().screenWrapperFactory();

  ScreenInstance createScreen();
}
