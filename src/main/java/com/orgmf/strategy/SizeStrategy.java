package com.orgmf.strategy;
import com.orgmf.model.FileInfo;
public class SizeStrategy implements OrganizationStrategy {
    
    // Size thresholds in bytes
    private static final long SMALL_THRESHOLD = 1024 * 1024;           // 1 MB
    private static final long MEDIUM_THRESHOLD = 10 * 1024 * 1024;     // 10 MB
    private static final long LARGE_THRESHOLD = 100 * 1024 * 1024;     // 100 MB
    
    private final long smallThreshold;
    private final long mediumThreshold;
    private final long largeThreshold;
    public SizeStrategy(long smallThreshold, long mediumThreshold, long largeThreshold) {
        this.smallThreshold = smallThreshold;
        this.mediumThreshold = mediumThreshold;
        this.largeThreshold = largeThreshold;
    }
    public SizeStrategy() {
        this(SMALL_THRESHOLD, MEDIUM_THRESHOLD, LARGE_THRESHOLD);
    }
    
    @Override
    public String categorize(FileInfo fileInfo) {
        long size = fileInfo.getSize();
        
        if (size < smallThreshold) {
            return "Small (< 1 MB)";
        } else if (size < mediumThreshold) {
            return "Medium (1-10 MB)";
        } else if (size < largeThreshold) {
            return "Large (10-100 MB)";
        } else {
            return "Huge (> 100 MB)";
        }
    }
    
    @Override
    public String getStrategyName() {
        return "File Size";
    }
}