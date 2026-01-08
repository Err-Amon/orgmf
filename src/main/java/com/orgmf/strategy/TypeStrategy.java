package com.orgmf.strategy;
import com.orgmf.model.FileInfo;
import java.util.*;
public class TypeStrategy implements OrganizationStrategy {
    
    private static final Map<String, Set<String>> TYPE_MAPPINGS = new HashMap<>();
    
    static {
        // Documents
        TYPE_MAPPINGS.put("Documents", new HashSet<>(Arrays.asList(
            "pdf", "doc", "docx", "txt", "rtf", "odt", "xls", "xlsx", "ppt", "pptx",
            "csv", "ods", "odp", "pages", "numbers", "key", "md", "tex"
        )));
        
        // Images
        TYPE_MAPPINGS.put("Images", new HashSet<>(Arrays.asList(
            "jpg", "jpeg", "png", "gif", "bmp", "svg", "ico", "webp", "tiff", "tif",
            "raw", "cr2", "nef", "psd", "ai", "heic", "heif"
        )));
        
        // Videos
        TYPE_MAPPINGS.put("Videos", new HashSet<>(Arrays.asList(
            "mp4", "avi", "mkv", "mov", "wmv", "flv", "webm", "m4v", "mpg", "mpeg",
            "3gp", "f4v", "vob"
        )));
        
        // Audio
        TYPE_MAPPINGS.put("Audio", new HashSet<>(Arrays.asList(
            "mp3", "wav", "flac", "aac", "ogg", "wma", "m4a", "aiff", "ape", "opus"
        )));
        
        // Archives
        TYPE_MAPPINGS.put("Archives", new HashSet<>(Arrays.asList(
            "zip", "rar", "7z", "tar", "gz", "bz2", "xz", "iso", "dmg", "pkg"
        )));
        
        // Code
        TYPE_MAPPINGS.put("Code", new HashSet<>(Arrays.asList(
            "java", "py", "js", "html", "css", "cpp", "c", "h", "php", "rb", "go",
            "rs", "swift", "kt", "ts", "jsx", "tsx", "vue", "json", "xml", "yaml",
            "yml", "sql", "sh", "bat", "ps1"
        )));
        
        // Executables
        TYPE_MAPPINGS.put("Executables", new HashSet<>(Arrays.asList(
            "exe", "msi", "app", "deb", "rpm", "apk", "jar", "bin"
        )));
        
        // Fonts
        TYPE_MAPPINGS.put("Fonts", new HashSet<>(Arrays.asList(
            "ttf", "otf", "woff", "woff2", "eot"
        )));
        
        // Ebooks
        TYPE_MAPPINGS.put("Ebooks", new HashSet<>(Arrays.asList(
            "epub", "mobi", "azw", "azw3", "fb2"
        )));
    }
    
    @Override
    public String categorize(FileInfo fileInfo) {
        String extension = fileInfo.getExtension();
        
        if (extension.isEmpty()) {
            return "No Extension";
        }
        
        // Find matching category
        for (Map.Entry<String, Set<String>> entry : TYPE_MAPPINGS.entrySet()) {
            if (entry.getValue().contains(extension)) {
                return entry.getKey();
            }
        }
        
        // Default category for unknown types
        return "Other";
    }
    
    @Override
    public String getStrategyName() {
        return "File Type";
    }
}