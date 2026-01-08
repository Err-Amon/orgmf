package com.orgmf.cli;
public class CommandLineOptions {
    private boolean preview = false;
    private boolean help = false;
    private boolean autoConfirm = false;
    private String byStrategy = "type";  // default strategy
    private String target = null;  // null means use current directory
    private String dateFormat = "yyyy-MM";  // default date format
    
    // Getters
    public boolean isPreview() {
        return preview;
    }
    
    public boolean isHelp() {
        return help;
    }
    
    public boolean isAutoConfirm() {
        return autoConfirm;
    }
    
    public String getByStrategy() {
        return byStrategy;
    }
    
    public String getTarget() {
        return target;
    }
    
    public String getDateFormat() {
        return dateFormat;
    }
    
    // Setters
    public void setPreview(boolean preview) {
        this.preview = preview;
    }
    
    public void setHelp(boolean help) {
        this.help = help;
    }
    
    public void setAutoConfirm(boolean autoConfirm) {
        this.autoConfirm = autoConfirm;
    }
    
    public void setByStrategy(String byStrategy) {
        this.byStrategy = byStrategy;
    }
    
    public void setTarget(String target) {
        this.target = target;
    }
    
    public void setDateFormat(String dateFormat) {
        this.dateFormat = dateFormat;
    }
}