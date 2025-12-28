package detector;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import hashing.FileHashUtil;

public class DuplicateDetector {

    public static Map<String, List<File>> findDuplicates(
            Map<Long, List<File>> sizeMap) {

        Map<String, List<File>> hashMap = new HashMap<>();

        for (List<File> sameSizeFiles : sizeMap.values()) {

            if (sameSizeFiles.size() < 2)
                continue;

            for (File file : sameSizeFiles) {
                try {
                    String hash = FileHashUtil.getSHA256(file);
                    hashMap.computeIfAbsent(hash, k -> new ArrayList<>()).add(file);
                } catch (Exception e) {
                    System.out.println("Could not read file: " + file.getAbsolutePath());
                }
            }
        }
        return hashMap;
    }
}

