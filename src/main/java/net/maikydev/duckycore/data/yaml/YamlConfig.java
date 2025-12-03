package net.maikydev.duckycore.data.yaml;

import net.maikydev.duckycore.data.FilesUtils;
import net.maikydev.duckycore.exception.YamlException;
import net.maikydev.duckycore.text.Logger;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;

import java.io.*;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class YamlConfig {

    HashMap<String, Object> map;
    Yaml yaml;
    File file;

    /**
     * To create a simple yaml file you just have to provide a file
     * and then
     * @param file a yaml file
     * @return a loaded YamlConfig file
     */
    public static YamlConfig fromFile(File file) {
        YamlConfig config = new YamlConfig();
        config.file = file;
        return config.createYamlConfig();
    }
    /**
     * To create a simple yaml file you just have to provide a file
     * and then
     * @param fileName a relative path
     * @return a loaded YamlConfig file
     */
    public static YamlConfig fromFileName(String fileName) {
        YamlConfig config = new YamlConfig();

        try {
            config.file = FilesUtils.getFileByName(fileName);
        } catch (IOException e) {
            throw new YamlException("File was not found");
        }
        return config.createYamlConfig();
    }

    private YamlConfig createYamlConfig() {
        DumperOptions options = new DumperOptions();
        options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
        options.setPrettyFlow(true);
        this.yaml = new Yaml(options);
        this.map = new HashMap<>();
        this.loadConfig();
        return this;
    }

    /**
     * This method will reset the initial map, so any unsaved data will be
     * lost and reloaded from the files
     */
    public void loadConfig() {
        try {
            InputStream inputStream = new FileInputStream(file);
            map.clear();
            map = yaml.load(inputStream);
        } catch (Exception e) {
            throw new YamlException("Failed to load the file (" + e.getMessage() + ").");
        }
    }

    /**
     * This method will allow you to save the data you modified
     * into the main HashMap to the disk
     */
    public void saveConfig() {
        try (FileWriter writer = new FileWriter(file)) {
            yaml.dump(map, writer);
        } catch (IOException e) {
            throw new YamlException("Failed to save the file (" + e.getMessage() + ").");
        }
    }

    /**
     * This function will change the memory value of the key you provided
     * /!\ If you want to save the change to the config file, call saveConfig()
     * @param key The path where the update will happen
     * @param object Any object to set at the destination
     */
    public void setData(String key, Object object) {
        String[] path = key.split("\\.");
        if (path.length == 1) {
            map.put(path[0], object);
            return;
        }
        HashMap<String, Object> current = map;
        for (int i = 0; i < path.length; i++) {
            // We are at the last element, so lets add the object to the map :)
            if (i + 1 == path.length) {
                current.put(path[i], object);
                return;
            }
            // if the path is not found, we are adding a new one
            if (!current.containsKey(path[i]))
                current.put(path[i], new HashMap<String, Object>());
            // if there is an object at that path, not a map, we have the stop the process
            if (!(current.get(path[i]) instanceof HashMap))
                break;
            current = (HashMap<String, Object>) current.get(path[i]);
        }
        // if the return is not happen, we are sending an error message
        throw new YamlException("There is an object blocking the path");
    }

    public Object getAny(String key)  {
        String[] path = key.split("\\.");

        if(!map.containsKey(path[0]))
            throw new YamlException("There is no path by this name!");
        Object current = map.get(path[0]);
        path = Arrays.copyOfRange(path, 1, path.length);

        for (String s : path) {
            if (!(current instanceof HashMap))
                throw new YamlException("There is no path by this name!");
            HashMap<String, Object> curentMap = (HashMap<String, Object>) current;
            if(!curentMap.containsKey(s))
                throw new YamlException("There is no path by this name!");
            current = curentMap.get(s);
        }
        return current;
    }

    public HashMap<String, Object> getSubConfiguration(String key) {
        Object obj = getAny(key);
        return (obj instanceof HashMap) ? (HashMap<String, Object>) obj : null;
    }

    public ArrayList<String> getStringList(String key) {
        Object obj = getAny(key);
        return (obj instanceof ArrayList) ? (ArrayList<String>) obj : null;
    }

    public ArrayList<Integer> getIntList(String key) {
        Object obj = getAny(key);
        return (obj instanceof ArrayList) ? (ArrayList<Integer>) obj : null;
    }

    public String getString(String key) {
        Object obj = getAny(key);
        return (obj instanceof String) ? (String) obj : null;
    }

    public Integer getInt(String key) {
        Object obj = getAny(key);
        return (obj instanceof Integer) ? (Integer) obj : null;
    }

    public Boolean getBoolean(String key) {
        Object obj = getAny(key);
        return (obj instanceof Boolean) ? (Boolean) obj : null;
    }

    public boolean contains(String key) {
        try {
            getAny(key);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

}