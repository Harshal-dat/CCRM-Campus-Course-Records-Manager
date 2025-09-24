package edu.ccrm.io;

import edu.ccrm.config.AppConfig;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;

public class BackupService {
    private final AppConfig config = AppConfig.getInstance();

    public Path backupExports() throws IOException {
        Path exportDir = config.getExportDirectory();
        Path dest = config.getBackupDirectory().resolve("backup-" + config.timestamp());
        Files.createDirectories(dest);

        // Copy recursively using walkFileTree
        Files.walkFileTree(exportDir, new SimpleFileVisitor<>() {
            @Override
            public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException {
                Path target = dest.resolve(exportDir.relativize(dir));
                Files.createDirectories(target);
                return FileVisitResult.CONTINUE;
            }

            @Override
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                Path target = dest.resolve(exportDir.relativize(file));
                Files.copy(file, target, StandardCopyOption.REPLACE_EXISTING);
                return FileVisitResult.CONTINUE;
            }
        });
        return dest;
    }
}


