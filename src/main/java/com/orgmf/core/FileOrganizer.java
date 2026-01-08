package com.orgmf.core;

import com.orgmf.model.FileInfo;
import com.orgmf.model.OrganizationPlan;
import com.orgmf.strategy.OrganizationStrategy;
import com.orgmf.util.Logger;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public class FileOrganizer {
    private final File targetDirectory;
    private final OrganizationStrategy strategy;
    
    public FileOrganizer(File targetDirectory, OrganizationStrategy strategy) {
        this.targetDirectory = targetDirectory;
        this.strategy = strategy;
    }

    public void preview() {
        Logger.info("=== PREVIEW MODE ===");
        Logger.info("Analyzing files in: " + targetDirectory.getAbsolutePath());
        
        OrganizationPlan plan = createOrganizationPlan();
        
        if (plan.isEmpty()) {
            Logger.info("No files to organize.");
            return;
        }
        
        displayPlan(plan);
    }

    public void organize() {
        Logger.info("=== ORGANIZING FILES ===");
        
        OrganizationPlan plan = createOrganizationPlan();
        
        if (plan.isEmpty()) {
            Logger.info("No files to organize.");
            return;
        }
        
        displayPlan(plan);
        
        executePlan(plan);
        
        Logger.success("\nOrganization complete!");
        Logger.success("Organized " + plan.getTotalFiles() + " files into " + 
                      plan.getCategoryCount() + " categories.");
    }
   
    private OrganizationPlan createOrganizationPlan() {
        List<FileInfo> files = scanDirectory();
        OrganizationPlan plan = new OrganizationPlan();
        
        for (FileInfo fileInfo : files) {
            String category = strategy.categorize(fileInfo);
            plan.addFile(category, fileInfo);
        }
        
        return plan;
    }
  
    private List<FileInfo> scanDirectory() {
        List<FileInfo> files = new ArrayList<>();
        File[] fileArray = targetDirectory.listFiles();
        
        if (fileArray == null) {
            return files;
        }
        
        for (File file : fileArray) {
            // Skip directories and hidden files
            if (file.isFile() && !file.isHidden()) {
                files.add(new FileInfo(file));
            }
        }
        
        return files;
    }
 
    private void displayPlan(OrganizationPlan plan) {
        Logger.info("\n=== Organization Plan ===");
        Logger.info("Strategy: " + strategy.getStrategyName());
        Logger.info("Total files: " + plan.getTotalFiles());
        Logger.info("Categories: " + plan.getCategoryCount());
        Logger.info("");
        
        Map<String, List<FileInfo>> categories = plan.getCategories();
        
        for (Map.Entry<String, List<FileInfo>> entry : categories.entrySet()) {
            String category = entry.getKey();
            List<FileInfo> categoryFiles = entry.getValue();
            
            Logger.category(category + " (" + categoryFiles.size() + " files)");
            
            // Show first 5 files as examples
            int displayCount = Math.min(5, categoryFiles.size());
            for (int i = 0; i < displayCount; i++) {
                Logger.file("  - " + categoryFiles.get(i).getName());
            }
            
            if (categoryFiles.size() > 5) {
                Logger.file("  ... and " + (categoryFiles.size() - 5) + " more");
            }
            Logger.info("");
        }
    }
 
    private void executePlan(OrganizationPlan plan) {
        Logger.info("\n=== Executing Organization ===");
        
        Map<String, List<FileInfo>> categories = plan.getCategories();
        int successCount = 0;
        int failCount = 0;
        
        for (Map.Entry<String, List<FileInfo>> entry : categories.entrySet()) {
            String category = entry.getKey();
            List<FileInfo> files = entry.getValue();
            
            // Create category directory
            File categoryDir = new File(targetDirectory, category);
            if (!categoryDir.exists()) {
                if (!categoryDir.mkdirs()) {
                    Logger.error("Failed to create directory: " + categoryDir.getAbsolutePath());
                    failCount += files.size();
                    continue;
                }
            }
            
            // Move files
            for (FileInfo fileInfo : files) {
                try {
                    File source = fileInfo.getFile();
                    File destination = new File(categoryDir, fileInfo.getName());
                    
                    // Handle duplicate filenames
                    destination = resolveFileNameConflict(destination);
                    
                    Files.move(source.toPath(), destination.toPath(), 
                              StandardCopyOption.ATOMIC_MOVE);
                    
                    successCount++;
                    Logger.file("Moved: " + fileInfo.getName() + " -> " + category + "/");
                    
                } catch (IOException e) {
                    failCount++;
                    Logger.error("Failed to move " + fileInfo.getName() + ": " + e.getMessage());
                }
            }
        }
        
        Logger.info("\nSummary: " + successCount + " files moved successfully, " + 
                   failCount + " failed.");
    }

    private File resolveFileNameConflict(File file) {
        if (!file.exists()) {
            return file;
        }
        
        String parent = file.getParent();
        String name = file.getName();
        
        int dotIndex = name.lastIndexOf('.');
        String baseName = dotIndex > 0 ? name.substring(0, dotIndex) : name;
        String extension = dotIndex > 0 ? name.substring(dotIndex) : "";
        
        int counter = 1;
        File newFile;
        
        do {
            String newName = baseName + "_" + counter + extension;
            newFile = new File(parent, newName);
            counter++;
        } while (newFile.exists());
        
        return newFile;
    }
}