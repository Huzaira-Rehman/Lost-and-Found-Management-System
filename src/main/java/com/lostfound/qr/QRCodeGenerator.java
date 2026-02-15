package com.lostfound.qr;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.client.j2se.MatrixToImageWriter;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

public class QRCodeGenerator {

    public static String generateQR(String text, String filePath) {

        try {
            int size = 250;

            BitMatrix matrix = new MultiFormatWriter()
                    .encode(text, BarcodeFormat.QR_CODE, size, size);

            Path path = Paths.get(filePath);

            File parent = path.getParent().toFile();
            if (!parent.exists()) {
                parent.mkdirs(); // ensure folder exists
            }

            MatrixToImageWriter.writeToPath(matrix, "PNG", path);

            return filePath; // SUCCESS
        } catch (Exception e) {
            e.printStackTrace();
            return null; // FAIL
        }
    }
}
