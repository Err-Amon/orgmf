package com.orgmf.strategy;
import com.orgmf.model.FileInfo;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class DateStrategy implements OrganizationStrategy {
    
    private final DateTimeFormatter formatter;
    private final String dateFormat;
    public DateStrategy(String dateFormat) {
        this.dateFormat = dateFormat;
        try {
            this.formatter = DateTimeFormatter.ofPattern(dateFormat);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid date format: " + dateFormat);
        }
    }
    public DateStrategy() {
        this("yyyy-MM");
    }
    
    @Override
    public String categorize(FileInfo fileInfo) {
        LocalDateTime lastModified = fileInfo.getLastModified();
        return lastModified.format(formatter);
    }
    
    @Override
    public String getStrategyName() {
        return "Date (format: " + dateFormat + ")";
    }
}