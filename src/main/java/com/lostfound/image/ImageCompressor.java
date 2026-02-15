package com.lostfound.image;

import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;

public class ImageCompressor {

    public static void compress(File input, File output) {
        try {
            BufferedImage img = ImageIO.read(input);
            ImageIO.write(img, "jpg", output);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
