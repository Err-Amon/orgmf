package com.orgmf.model;

import java.util.*;
public class OrganizationPlan {
    private final Map<String, List<FileInfo>> categories;
    
    public OrganizationPlan() {
        this.categories = new LinkedHashMap<>();  // Preserve insertion order
    }
    public void addFile(String category, FileInfo fileInfo) {
        categories.computeIfAbsent(category, k -> new ArrayList<>()).add(fileInfo);
    }
    public Map<String, List<FileInfo>> getCategories() {
        return Collections.unmodifiableMap(categories);
    }
    public int getTotalFiles() {
        return categories.values().stream()
                .mapToInt(List::size)
                .sum();
    }
    public int getCategoryCount() {
        return categories.size();
    }
    public boolean isEmpty() {
        return categories.isEmpty();
    }
    public List<FileInfo> getFilesInCategory(String category) {
        return categories.getOrDefault(category, Collections.emptyList());
    }
}