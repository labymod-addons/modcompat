package net.labymod.addons.modcompat.modmenu.launch;

import net.labymod.addons.modcompat.acessor.ModMenuAccessor;
import net.labymod.addons.modcompat.hook.AddonHooks;
import net.labymod.addons.modcompat.mod.fix.ModFixEntrypoint;
import net.labymod.addons.modcompat.modmenu.ModMenuButtonTextureMapper;
import net.labymod.addons.modcompat.modmenu.configuration.ModMenuHookConfiguration;
import net.labymod.api.Laby;
import net.labymod.api.configuration.settings.Setting;
import net.labymod.api.configuration.settings.SettingHandler;
import net.labymod.api.configuration.settings.type.RootSettingRegistry;
import net.labymod.api.event.Subscribe;
import net.labymod.api.event.addon.lifecycle.GlobalAddonPostEnableEvent;
import net.labymod.api.models.addon.annotation.AddonEntryPoint;
import net.labymod.api.models.addon.annotation.AddonEntryPoint.Point;
import net.labymod.api.models.version.Version;
import net.labymod.api.service.CustomServiceLoader;
import net.labymod.api.service.CustomServiceLoader.ServiceType;
import org.jetbrains.annotations.Nullable;

@AddonEntryPoint(Point.LOAD)
public class ModMenuEntrypoint extends ModFixEntrypoint {

  public static final String MOD_ID = "modmenu";
  private static final String LABYFABRIC_ADDON_ID = "labyfabric";

  private static ModMenuAccessor accessor;
  private static boolean accessorLoaded;

  public ModMenuEntrypoint() {
    super(MOD_ID);
  }

  /**
   * The accessor for the running Minecraft version, or {@code null} if this version has none.
   * Loaded as a version specific service: each compat module generates its own
   * {@code VersionedReferenceStorage} in the same package, so only one of them survives in the
   * addon jar and an {@code @Implements} reference can end up missing.
   */
  public static @Nullable ModMenuAccessor accessor() {
    if (!accessorLoaded) {
      accessorLoaded = true;
      for (ModMenuAccessor service : CustomServiceLoader.load(
          ModMenuAccessor.class,
          ModMenuEntrypoint.class.getClassLoader(),
          ServiceType.ADVANCED
      )) {
        accessor = service;
        break;
      }
    }
    return accessor;
  }

  @Override
  public void initialize(Version version) {
    if (super.isModLoaded()) {
      Laby.labyAPI().eventBus().registerListener(new ModMenuButtonTextureMapper());
    }
    Laby.labyAPI().eventBus().registerListener(this);
  }

  @Subscribe
  public void registerModMenuSetting(GlobalAddonPostEnableEvent event) {
    if (!LABYFABRIC_ADDON_ID.equals(event.addonInfo().getNamespace())) {
      return;
    }

    RootSettingRegistry addonSettings = AddonHooks.instance().getAddonSettings(LABYFABRIC_ADDON_ID);
    if (addonSettings != null) {
      boolean modMenuAvailable = super.isModLoaded() && accessor() != null;

      AddonHooks.instance()
          .registerSubSettings(LABYFABRIC_ADDON_ID, ModMenuHookConfiguration.class);

      addonSettings.findSetting((CharSequence) "openModMenu").ifPresent(
          setting ->
              setting.asElement().setHandler(new SettingHandler() {
                @Override
                public void created(Setting setting) {
                }

                @Override
                public void initialized(Setting setting) {
                }

                @Override
                public boolean isEnabled(Setting setting) {
                  return modMenuAvailable;
                }
              })
      );
    }
  }
}
