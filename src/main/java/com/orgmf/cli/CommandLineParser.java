package com.orgmf.cli;

/**
 * Parses command line arguments into structured options
 */
public class CommandLineParser {
    
    public static CommandLineOptions parse(String[] args) {
        CommandLineOptions options = new CommandLineOptions();
        
        if (args.length == 0) {
            throw new IllegalArgumentException("No command specified. Use 'organize' or 'preview'");
        }
        
        String command = args[0].toLowerCase();
        
        // Validate command
        if (!command.equals("organize") && !command.equals("preview") && !command.equals("--help")) {
            throw new IllegalArgumentException("Unknown command: " + command + ". Use 'organize' or 'preview'");
        }
        
        if (command.equals("--help")) {
            options.setHelp(true);
            return options;
        }
        
        options.setPreview(command.equals("preview"));
        
        // Parse remaining arguments
        for (int i = 1; i < args.length; i++) {
            String arg = args[i];
            
            if (arg.equals("--help")) {
                options.setHelp(true);
                return options;
            } else if (arg.equals("--yes")) {
                options.setAutoConfirm(true);
            } else if (arg.startsWith("--by=")) {
                String strategy = arg.substring(5);
                if (!isValidStrategy(strategy)) {
                    throw new IllegalArgumentException("Invalid strategy: " + strategy);
                }
                options.setByStrategy(strategy);
            } else if (arg.startsWith("--target=")) {
                options.setTarget(arg.substring(9));
            } else if (arg.startsWith("--date-format=")) {
                options.setDateFormat(arg.substring(14));
            } else {
                throw new IllegalArgumentException("Unknown argument: " + arg);
            }
        }
        
        return options;
    }
    
    private static boolean isValidStrategy(String strategy) {
        String lower = strategy.toLowerCase();
        return lower.equals("type") || lower.equals("date") || lower.equals("size");
    }
}