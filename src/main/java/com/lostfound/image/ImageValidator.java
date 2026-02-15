package com.lostfound.image;

import java.io.File;

public class ImageValidator {

    public static boolean isValid(File file) {
        String name = file.getName().toLowerCase();

        if (!(name.endsWith(".jpg") || name.endsWith(".jpeg") || name.endsWith(".png")))
            return false;

        long maxSize = 5 * 1024 * 1024; // 5 MB
        return file.length() <= maxSize;
    }
}
