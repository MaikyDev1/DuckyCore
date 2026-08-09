package net.maikydev.duckycore.data;

import net.maikydev.duckycore.data.json.objects.JsonObject;

import java.io.*;
import java.net.URL;
import java.nio.file.Files;

public class FilesUtils {

    public static File getFileByName(String fileName) throws IOException {
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        URL resource = classLoader.getResource(fileName);
        if (resource == null) {
            throw new IOException("File not found!");
        }
        return new File(resource.getFile());
    }

}
