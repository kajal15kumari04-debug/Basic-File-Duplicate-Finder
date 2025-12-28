package main;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import scanner.DirectoryScanner;
import grouping.FileSizeGrouper;
import detector.DuplicateDetector;
import report.ReportPrinter;

public class DuplicateFileFinderApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Ask user for directory path
        System.out.print("Enter the directory path to scan: ");
        String path = sc.nextLine();

        File root = new File(path);

        // Validate directory
        if (!root.exists() || !root.isDirectory()) {
            System.out.println("Invalid directory path.");
            sc.close();
            return;
        }

        // Scan all files
        List<File> allFiles = DirectoryScanner.scan(root);

        // Group files by size
        Map<Long, List<File>> sizeMap =
                FileSizeGrouper.groupBySize(allFiles);

        // Detect duplicates using hash
        Map<String, List<File>> duplicates =
                DuplicateDetector.findDuplicates(sizeMap);

        // Print report
        ReportPrinter.print(duplicates);

        sc.close();
    }
}
