package com.lostfound.reports;

import com.google.gson.Gson;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.FileOutputStream;
import java.util.List;

public class PDFExporter {

    public <T> void export(List<T> items, String filePath) throws Exception {

        if (items == null || items.isEmpty()) {
            throw new Exception("No data available to export.");
        }

        // Create PDF document
        Document document = new Document();

        // Attach writer
        PdfWriter.getInstance(document, new FileOutputStream(filePath));

        document.open();

        Gson gson = new Gson();

        for (T item : items) {
            document.add(new Paragraph(gson.toJson(item)));
            document.add(new Paragraph("----------------------------------------"));
        }

        document.close();
    }
}
