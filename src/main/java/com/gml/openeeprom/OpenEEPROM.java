package com.gml.openeeprom;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

@Mod(
        modid = OpenEEPROM.MODID,
        name = "OpenEEPROM",
        version = "1.0-SNAPSHOT",
        dependencies = "after:OpenComputers"
)
public class OpenEEPROM {

    public static final String MODID = "openeeprom";

    @Mod.Instance(MODID)
    public static OpenEEPROM INSTANCE;

    public static Config cfg = null;

    @SidedProxy(clientSide = "com.gml.openeeprom.ClientProxy", serverSide = "com.gml.openeeprom.CommonProxy")
    public static CommonProxy proxy;

    @Mod.EventHandler
    public void preinit(FMLPreInitializationEvent event) {
        try {
            listFilesForFolder(new File(proxy.getBaseFolder().toString() + "\\mods\\openeeprom\\lua\\"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void listFilesForFolder(final File folder) throws IOException {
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
                            ItemStack eeprom = li.cil.oc.api.Items.registerEEPROM(name, code, new byte[255], isReadOnly);
                            eeprom.setStackDisplayName(name);

                            System.out.println("Registering a eeprom with name " + name);
                        }
                    } else {
                        System.out.println("Not an eeprom");
                    }
                }
            }
        }
    }

    class Config
    {
        Properties configFile;
        public Config(String path)
        {
            configFile = new java.util.Properties();
            try {
                configFile.load(new FileInputStream(path));
            }catch(Exception eta){
                eta.printStackTrace();
            }
        }
        public String getString(String key, String defultVal) {
            String value = this.configFile.getProperty(key, defultVal);
            return value;
        }
        public Boolean getBool(String key, String defultVal) {
            String value = this.configFile.getProperty(key, defultVal);
            return Boolean.parseBoolean(value);
        }
    }
}
