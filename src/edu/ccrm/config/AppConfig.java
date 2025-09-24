package edu.ccrm.config;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class AppConfig {
    private static final AppConfig INSTANCE = new AppConfig();

    private Path dataDirectory;
    private Path exportDirectory;
    private Path backupDirectory;

    private AppConfig() { }

    public static AppConfig getInstance() {
        return INSTANCE;
    }

    public void initialize() {
        String baseDir = System.getProperty("user.dir");
        this.dataDirectory = Path.of(baseDir, "data");
        this.exportDirectory = Path.of(baseDir, "exports");
        this.backupDirectory = Path.of(baseDir, "backups");
        try {
            Files.createDirectories(dataDirectory);
            Files.createDirectories(exportDirectory);
            Files.createDirectories(backupDirectory);
        } catch (Exception e) {
            throw new IllegalStateException("Failed to initialize directories", e);
        }
    }

    public Path getDataDirectory() { return dataDirectory; }
    public Path getExportDirectory() { return exportDirectory; }
    public Path getBackupDirectory() { return backupDirectory; }

    public String timestamp() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
    }
}


