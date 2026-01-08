package com.orgmf;
import com.orgmf.cli.CommandLineParser;
import com.orgmf.cli.CommandLineOptions;
import com.orgmf.core.FileOrganizer;
import com.orgmf.strategy.*;
import com.orgmf.util.Logger;

import java.io.File;
import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        try{
            CommandLineOptions options = CommandLineParser.parse(args);
            if(options.isHelp()){
                printHelp();
                return;
            }
            File targetDir = resolveTargetDirectory(options.getTarget());
            if(!validateTargetDirectory(targetDir)){
                System.exit(1);
            }
            Logger.info("Organizing files in : "+ targetDir.getAbsolutePath());
            OrganizationStrategy strategy = selectStrategy(options);
            FileOrganizer organizer = new FileOrganizer(targetDir, strategy);
            if (options.isPreview()) {
                organizer.preview();
            } else {
                if (confirmExecution(options)) {
                    organizer.organize();
                } else {
                    Logger.info("Operation cancelled by user.");
                }
            }
            
        } catch (Exception e) {
            Logger.error("Error: " + e.getMessage());
            System.exit(1);
        }
    }
    private static File resolveTargetDirectory(String target) {
        if (target == null || target.trim().isEmpty()) {
            // Use current working directory
            return new File(System.getProperty("user.dir"));
        }
        return new File(target);
    }
    private static boolean validateTargetDirectory(File dir) {
        if (!dir.exists()) {
            Logger.error("Directory does not exist: " + dir.getAbsolutePath());
            return false;
        }
        
        if (!dir.isDirectory()) {
            Logger.error("Path is not a directory: " + dir.getAbsolutePath());
            return false;
        }
        
        if (!dir.canRead()) {
            Logger.error("Cannot read directory: " + dir.getAbsolutePath());
            return false;
        }
        
        if (!dir.canWrite()) {
            Logger.error("Cannot write to directory: " + dir.getAbsolutePath());
            return false;
        }
        
        return true;
    }
    private static OrganizationStrategy selectStrategy(CommandLineOptions options) {
        String strategyType = options.getByStrategy();
        
        switch (strategyType.toLowerCase()) {
            case "date":
                return new DateStrategy(options.getDateFormat());
            case "size":
                return new SizeStrategy();
            case "type":
            default:
                return new TypeStrategy();
        }
    }
    private static boolean confirmExecution(CommandLineOptions options) {
        if (options.isAutoConfirm()) {
            return true;
        }
        
        System.out.print("\nProceed with organizing files? (y/n): ");
        Scanner scanner = new Scanner(System.in);
        String response = scanner.nextLine().trim().toLowerCase();
        
        return response.equals("y") || response.equals("yes");
    }
    private static void printHelp() {
        System.out.println("OrganizeMyFiles (orgmf) - Intelligent File Organizer");
        System.out.println("\nUsage:");
        System.out.println("  orgmf organize [options]");
        System.out.println("  orgmf preview [options]");
        System.out.println("\nOptions:");
        System.out.println("  --by=<strategy>        Organization strategy: type, date, size (default: type)");
        System.out.println("  --target=<path>        Target directory (default: current directory)");
        System.out.println("  --date-format=<fmt>    Date format for date strategy (default: yyyy-MM)");
        System.out.println("  --yes                  Auto-confirm without prompting");
        System.out.println("  --help                 Show this help message");
        System.out.println("\nExamples:");
        System.out.println("  orgmf organize --by=type");
        System.out.println("  orgmf organize --target=/path/to/folder --by=date");
        System.out.println("  orgmf preview --by=size");
    }
        }
    
    

