package net.labymod.addons.modcompat.replaymod;

import net.labymod.addons.modcompat.acessor.ReplayMod;
import net.labymod.api.service.CustomServiceLoader;
import net.labymod.api.service.CustomServiceLoader.ServiceType;
import org.jetbrains.annotations.Nullable;

public final class ReplayModUtil {

  private static ReplayMod replayMod;
  private static boolean replayModLoaded;

  private ReplayModUtil() {
  }

  /**
   * The accessor for the running Minecraft version, or {@code null} if this version has none.
   * Loaded as a version specific service: each compat module generates its own
   * {@code VersionedReferenceStorage} in the same package, so only one of them survives in the
   * addon jar and an {@code @Implements} reference can end up missing.
   */
  public static @Nullable ReplayMod replayMod() {
    if (!replayModLoaded) {
      replayModLoaded = true;
      for (ReplayMod service : CustomServiceLoader.load(
          ReplayMod.class,
          ReplayModUtil.class.getClassLoader(),
          ServiceType.ADVANCED
      )) {
        replayMod = service;
        break;
      }
    }
    return replayMod;
  }

  public static void displayViewer() {
    ReplayMod replayMod = replayMod();
    if (replayMod != null) {
      replayMod.displayViewer();
    }
  }

  public static boolean isRelayOverlayVisible() {
    ReplayMod replayMod = replayMod();
    return replayMod != null && replayMod.isRelayOverlayVisible();
  }

  public static boolean hasReplayHandler() {
    ReplayMod replayMod = replayMod();
    return replayMod != null && replayMod.hasReplayHandler();
  }
}
