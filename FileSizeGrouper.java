package grouping;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FileSizeGrouper {

    public static Map<Long, List<File>> groupBySize(List<File> files) {

        Map<Long, List<File>> sizeMap = new HashMap<>();

        for (File file : files) {
            long size = file.length();
            sizeMap.computeIfAbsent(size, k -> new ArrayList<>()).add(file);
        }
        return sizeMap;
    }
}
