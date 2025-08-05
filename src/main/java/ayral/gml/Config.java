package ayral.gml;

import java.io.FileInputStream;
import java.util.Properties;

public class Config {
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
