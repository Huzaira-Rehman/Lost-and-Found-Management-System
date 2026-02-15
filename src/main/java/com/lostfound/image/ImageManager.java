package com.lostfound.image;

import com.lostfound.storage.FileHelper;
import java.io.File;
import java.time.LocalDate;

public class ImageManager {

    public static void saveItemImage(String itemId, File file) {
        if (!ImageValidator.isValid(file)) {
            System.out.println("Invalid image.");
            return;
        }

        // Save original
        File storage = new File("data/images/" + itemId + ".jpg");
        file.renameTo(storage);

        // Save thumbnail
        File thumb = new File("data/images/thumbnails/" + itemId + "_thumb.jpg");
        ThumbnailGenerator.generate(storage, thumb, 150, 150);

        // Save record
        ImageFile info = new ImageFile(itemId, storage.getPath(), LocalDate.now().toString());
        FileHelper.saveImage(info);
    }
}
