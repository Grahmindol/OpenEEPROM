package com.gml.openeeprom;

import net.minecraftforge.fml.server.FMLServerHandler;

import java.io.IOException;
import java.nio.file.Path;

public class CommonProxy {
    public Path getBaseFolder() throws IOException {
        Path universeFolder = FMLServerHandler.instance().getSavesDirectory().toPath();
        return universeFolder;
    }
}
