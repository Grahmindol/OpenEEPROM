package com.gml.openeeprom;

import net.minecraft.client.Minecraft;

import java.io.IOException;
import java.nio.file.Path;

public class ClientProxy extends CommonProxy{
    @Override
    public Path getBaseFolder() throws IOException {
        return Minecraft.getMinecraft().gameDir.toPath();
    }
}
