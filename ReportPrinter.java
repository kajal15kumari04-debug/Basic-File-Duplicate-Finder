package report;

import java.io.File;
import java.util.List;
import java.util.Map;

public class ReportPrinter {

    public static void print(Map<String, List<File>> duplicates) {

        int group = 1;
        boolean found = false;

        for (List<File> files : duplicates.values()) {
            if (files.size() > 1) {
                found = true;
                System.out.println("\nDuplicate Group " + group + ":");
                for (File file : files) {
                    System.out.println(" - " + file.getAbsolutePath());
                }
                group++;
            }
        }

        if (!found) {
            System.out.println("No duplicate files found.");
        }
    }
}
