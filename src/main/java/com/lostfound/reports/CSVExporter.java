package com.lostfound.reports;

import com.google.gson.Gson;
import java.io.FileWriter;
import java.util.List;

public class CSVExporter {

    public static <T> void export(List<T> items, String filePath) throws Exception {

        if (items == null || items.isEmpty()) {
            throw new Exception("No data available to export.");
        }

        FileWriter writer = new FileWriter(filePath);

        Gson gson = new Gson();

        // Convert first object to map to extract headers
        var first = gson.toJsonTree(items.get(0)).getAsJsonObject();

        // Write CSV headers
        boolean firstColumn = true;
        for (String key : first.keySet()) {
            if (!firstColumn)
                writer.append(",");
            writer.append(key);
            firstColumn = false;
        }
        writer.append("\n");

        // Write rows
        for (T item : items) {
            var obj = gson.toJsonTree(item).getAsJsonObject();
            firstColumn = true;

            for (String key : obj.keySet()) {
                if (!firstColumn)
                    writer.append(",");
                writer.append(obj.get(key).getAsString());
                firstColumn = false;
            }
            writer.append("\n");
        }

        writer.flush();
        writer.close();
    }
}
