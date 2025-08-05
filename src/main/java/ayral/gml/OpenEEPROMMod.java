package ayral.gml;

import net.minecraft.client.Minecraft;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.fml.LogicalSidedProvider;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.server.ServerLifecycleHooks;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Path;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(OpenEEPROMMod.MOD_ID)
public class OpenEEPROMMod
{
    public static final String MOD_ID = "openeeprom";

    // Directly reference a log4j logger.
    private static final Logger LOGGER = LogManager.getLogger();

    public OpenEEPROMMod() {
        // Register the setup method for modloading
        FMLJavaModLoadingContext.get().getModEventBus().register(this);
    }

    @SubscribeEvent
    public void setup(FMLCommonSetupEvent event)
    {
        try {
            listFilesForFolder(new File(getBaseFolder() + "\\mods\\openeeprom\\lua\\"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Path getBaseFolder() {
        try {
            // Serveur (dédié ou intégré)
            if (LogicalSidedProvider.WORKQUEUE.get(LogicalSide.SERVER) != null) {
                MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
                return server.getServerDirectory().toPath();
            }
        } catch (Exception ignored) {}

        try {
            // Client
            return Minecraft.getInstance().gameDirectory.toPath();
        } catch (Exception ignored) {}

        throw new IllegalStateException("Impossible de déterminer le dossier de base (ni client ni serveur actif).");
    }

    public void listFilesForFolder(final File folder) throws IOException {
        Config cfg;
        File[] files = folder.listFiles();
        if (files != null) {
            for (final File fileEntry : files) {
                if (fileEntry.isDirectory()) {
                    if (new File(fileEntry+"/.eeprom.cfg").isFile()) {
                        cfg = new Config(fileEntry + "\\.eeprom.cfg");
                        String name = cfg.getString("name", fileEntry.getName());
                        Boolean isReadOnly = cfg.getBool("isReadOnly", "true");
                        if (new File(fileEntry+"/code.lua").isFile()) {
                            FileInputStream fl = new FileInputStream(new File(fileEntry+"/code.lua"));
                            byte[] code = new byte[(int)new File(fileEntry+"/code.lua").length()];
                            fl.read(code);
                            fl.close();
                            li.cil.oc.api.Items.registerEEPROM(name, code, new byte[255], isReadOnly);

                            System.out.println("Registering a eeprom with name " + name);
                        }
                    } else {
                        System.out.println("Not an eeprom");
                    }
                }
            }
        }
    }
}