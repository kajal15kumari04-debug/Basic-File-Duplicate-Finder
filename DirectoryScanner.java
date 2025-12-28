package scanner;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class DirectoryScanner {

    public static List<File> scan(File root) {
        List<File> files = new ArrayList<>();
        scanRecursive(root, files);
        return files;
    }

    private static void scanRecursive(File dir, List<File> files) {
        File[] list = dir.listFiles();
        if (list == null) return;

        for (File file : list) {
            if (file.isDirectory()) {
                scanRecursive(file, files);
            } else {
                files.add(file);
            }
        }
    }
}
