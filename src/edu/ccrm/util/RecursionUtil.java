package edu.ccrm.util;

import java.io.IOException;
import java.nio.file.*;

public class RecursionUtil {
    // Recursively compute total size of directory
    public static long totalSize(Path dir) throws IOException {
        if (!Files.exists(dir)) return 0L; // guard clause
        if (Files.isRegularFile(dir)) {
            return Files.size(dir);
        }
        long sum = 0;
        try (DirectoryStream<Path> ds = Files.newDirectoryStream(dir)) {
            for (Path p : ds) {
                sum += totalSize(p); // recursion
            }
        }
        return sum;
    }
}


