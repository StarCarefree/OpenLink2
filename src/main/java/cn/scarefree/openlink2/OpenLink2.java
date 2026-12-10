package cn.scarefree.openlink2;

import cn.scarefree.openlink2.utils.AesUtils;
import cn.scarefree.openlink2.platform.Platform;

import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
//? <1.19.2 {
/*import net.minecraft.network.chat.TranslatableComponent;
*///?}
//? fabric {
/*import cn.scarefree.openlink2.platform.fabric.FabricPlatform;
*///?} neoforge {
/*import cn.scarefree.openlink2.platform.neoforge.NeoforgePlatform;
 *///?} forge {
import cn.scarefree.openlink2.platform.forge.ForgePlatform;
//?}
import javax.crypto.SecretKey;
import java.nio.file.Path;
import java.nio.file.Paths;

//TODO: 增加packagemode，修改StoragePath至游戏目录下
@SuppressWarnings("LoggingSimilarMessage")
public class OpenLink2 {

	public static final String MOD_ID = /*$ mod_id*/ "openlink2";
	public static final String MOD_VERSION = /*$ mod_version*/ "0.1.0";
	public static final String MOD_FRIENDLY_NAME = /*$ mod_name*/ "OpenLink 2";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	public static final Path STORAGE_PATH = getStoragePath();
	public static final SecretKey AES_KEY = AesUtils.deriveKeyFromMachine();

	private static final Platform PLATFORM = createPlatformInstance();

	public static void onInitialize() {
		LOGGER.info("Initializing {} on {}", MOD_ID, OpenLink2.xplat().loader());
		LOGGER.debug("{}: { version: {}; friendly_name: {} }", MOD_ID, MOD_VERSION, MOD_FRIENDLY_NAME);
	}

	public static void onInitializeClient() {
		LOGGER.info("Initializing {} Client on {}", MOD_ID, OpenLink2.xplat().loader());
		LOGGER.debug("{}: { version: {}; friendly_name: {} }", MOD_ID, MOD_VERSION, MOD_FRIENDLY_NAME);
	}

	public static Platform xplat() {
		return PLATFORM;
	}

	public static Path getStoragePath() {
		String userHome = System.getProperty("user.home");
		if (userHome == null || userHome.isEmpty()) {
			userHome = System.getenv("HOME");
			if (userHome == null || userHome.isEmpty()) {
				userHome = System.getenv("USERPROFILE");
				if(userHome == null || userHome.isEmpty()) {
					userHome = ".";
				}
			}
		}
		return Paths.get(userHome, ".openlink2");
	}

	private static Platform createPlatformInstance() {
		//? fabric {
		/*return new FabricPlatform();
		*///?} neoforge {
		/*return new NeoforgePlatform();
		 *///?} forge {
		return new ForgePlatform();
		 //?}
	}

	public static ResourceLocation id(String path) {
		//? > 1.20.1 {
		/*return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
		 *///?} <= 1.20.1 {
		return new ResourceLocation(MOD_ID, path);
		//?}
	}

	public static ResourceLocation id(String namespace, String path) {
		//? > 1.20.1 {
		/*return ResourceLocation.fromNamespaceAndPath(namespace, path);
		 *///?} <= 1.20.1 {
		return new ResourceLocation(namespace, path);
		//?}
	}

	public static MutableComponent translatable(String key, Object... args) {
		//? < 1.19.2 {
		/*return new TranslatableComponent(key, args);
		 *///?} >= 1.19.2 {
		return Component.translatable(key, args);
		//?}
	}
}
