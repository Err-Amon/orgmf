package com.orgmf.strategy;
import com.orgmf.model.FileInfo;


public interface OrganizationStrategy {
    
    String categorize(FileInfo fileInfo);
    String getStrategyName();
    
}
