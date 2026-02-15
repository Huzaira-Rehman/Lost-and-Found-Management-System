package com.lostfound.qr;

import com.lostfound.storage.FileHelper;
import java.io.File;

public class QRManager {

    // Generate QR for an item ID
    public static String createQRForItem(String itemId) {

        try {
            // PNG file path inside data/
            String filePath = "data/qr_" + itemId + ".png";

            // Text encoded inside QR
            String qrText = "ITEM-ID:" + itemId;

            // Call generator
            String generatedPath = QRCodeGenerator.generateQR(qrText, filePath);

            // If QR successfully created
            if (generatedPath != null) {
                FileHelper.saveQRHistory(itemId, generatedPath);
                return generatedPath; // return full PNG path
            }

            return null; // QR failed

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // Scan QR
    public static String scanQR(String imagePath) {
        try {
            return QRCodeScanner.scan(imagePath);
        } catch (Exception e) {
            e.printStackTrace();
            return "SCAN FAILED";
        }
    }
}
