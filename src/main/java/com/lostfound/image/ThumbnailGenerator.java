package com.lostfound.image;

import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;

public class ThumbnailGenerator {

    public static void generate(File input, File output, int width, int height) {
        try {
            BufferedImage img = ImageIO.read(input);
            Image scaled = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);

            BufferedImage thumb = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
            Graphics2D g = thumb.createGraphics();
            g.drawImage(scaled, 0, 0, null);
            g.dispose();

            ImageIO.write(thumb, "jpg", output);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
