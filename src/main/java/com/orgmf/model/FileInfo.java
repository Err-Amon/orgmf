package com.orgmf.model;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
public class FileInfo {
    private final File file;
    private final String name;
    private final String extension;
    private final long size;
    private final LocalDateTime lastModified;
    
    public FileInfo(File file) {
        this.file = file;
        this.name = file.getName();
        this.extension = extractExtension(file.getName());
        this.size = file.length();
        this.lastModified = extractLastModifiedTime(file);
    }
    private String extractExtension(String fileName) {
        int lastDot = fileName.lastIndexOf('.');
        if (lastDot > 0 && lastDot < fileName.length() - 1) {
            return fileName.substring(lastDot + 1).toLowerCase();
        }
        return "";  // No extension
    }
    private LocalDateTime extractLastModifiedTime(File file) {
        try {
            BasicFileAttributes attr = Files.readAttributes(file.toPath(), BasicFileAttributes.class);
            Instant instant = attr.lastModifiedTime().toInstant();
            return LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
        } catch (Exception e) {
            // Fallback to file.lastModified()
            return LocalDateTime.ofInstant(
                Instant.ofEpochMilli(file.lastModified()), 
                ZoneId.systemDefault()
            );
        }
    }
    
    // Getters
    public File getFile() {
        return file;
    }
    
    public String getName() {
        return name;
    }
    
    public String getExtension() {
        return extension;
    }
    
    public long getSize() {
        return size;
    }
    
    public LocalDateTime getLastModified() {
        return lastModified;
    }
    public String getFormattedSize() {
        if (size < 1024) {
            return size + " B";
        } else if (size < 1024 * 1024) {
            return String.format("%.2f KB", size / 1024.0);
        } else if (size < 1024 * 1024 * 1024) {
            return String.format("%.2f MB", size / (1024.0 * 1024));
        } else {
            return String.format("%.2f GB", size / (1024.0 * 1024 * 1024));
        }
    }
    
    @Override
    public String toString() {
        return name + " (" + getFormattedSize() + ")";
    }
}