# OrganizeMyFiles (orgmf)

**The Intelligent File Organizer** - Transform chaotic file structure into order with a single command.

## Key Features

- **Context-Aware**: Automatically operates on your current directory when no target is specified
- **Multiple Strategies**: Organize by file type, date, or size
- **Safe Preview Mode**: See what will happen before making any changes
- **Smart Conflict Resolution**: Handles duplicate filenames intelligently
- **Colorful Output**: Clear, color-coded console feedback
- **Non-Destructive**: Only moves files, never deletes (unless explicitly requested)

## Project Structure

```
com.orgmf/
├── Main.java                          # Application entry point
├── cli/
│   ├── CommandLineParser.java        # Argument parser
│   └── CommandLineOptions.java       # Options data class
├── core/
│   └── FileOrganizer.java            # Main organization engine
├── model/
│   ├── FileInfo.java                 # File metadata wrapper
│   └── OrganizationPlan.java         # Organization plan model
├── strategy/
│   ├── OrganizationStrategy.java     # Strategy interface
│   ├── TypeStrategy.java             # Organize by file type
│   ├── DateStrategy.java             # Organize by date
│   └── SizeStrategy.java             # Organize by size
└── util/
    └── Logger.java                    # Console output utility
```

## Usage

### Basic Commands

**Organize current directory by type (default):**
```bash
cd ~/Downloads
orgmf organize --by=type
```

**Preview before organizing:**
```bash
orgmf preview --by=date
```

**Organize a specific directory:**
```bash
orgmf organize --target=/path/to/folder --by=size
```

**Auto-confirm without prompting:**
```bash
orgmf organize --by=type --yes
```

### Organization Strategies

#### 1. By Type (Default)
Groups files by their category based on file extension:
- **Documents**: pdf, doc, docx, txt, xlsx, ppt, etc.
- **Images**: jpg, png, gif, svg, etc.
- **Videos**: mp4, avi, mkv, mov, etc.
- **Audio**: mp3, wav, flac, aac, etc.
- **Archives**: zip, rar, 7z, tar, etc.
- **Code**: java, py, js, html, css, etc.
- **Executables**: exe, msi, app, jar, etc.
- **And more...**

```bash
orgmf organize --by=type
```

#### 2. By Date
Creates folders based on file modification date:

```bash
# Default format (yyyy-MM): creates folders like "2024-01", "2024-02"
orgmf organize --by=date

# Custom format: creates folders like "2024-01-15"
orgmf organize --by=date --date-format=yyyy-MM-dd
```

#### 3. By Size
Sorts files into size buckets:
- **Small**: < 1 MB
- **Medium**: 1-10 MB
- **Large**: 10-100 MB
- **Huge**: > 100 MB

```bash
orgmf organize --by=size
```

## Example Output

```
Organizing files in: /home/user/Downloads

=== Organization Plan ===
Strategy: File Type
Total files: 42
Categories: 8

Documents (15 files)
  - report.pdf
  - notes.txt
  - spreadsheet.xlsx
  - presentation.pptx
  - invoice.pdf
  ... and 10 more

Images (12 files)
  - photo1.jpg
  - screenshot.png
  - logo.svg
  - banner.webp
  - diagram.png
  ... and 7 more

Archives (5 files)
  - backup.zip
  - project.tar.gz
  - data.7z
  - old_files.rar
  - archive.zip

... (continues)

Proceed with organizing files? (y/n): y

=== Executing Organization ===
Moved: report.pdf -> Documents/
Moved: photo1.jpg -> Images/
Moved: backup.zip -> Archives/
... (continues)

Organization complete!
Organized 42 files into 8 categories.
```

## Installation

### Prerequisites
- Java 8 or higher
- Maven 3.6+

### Quick Install

**On Unix/Linux/Mac:**
```bash
chmod +x install.sh
./install.sh
```

**On Windows:**
```cmd
install.bat
```

The installer will:
1. Build the project with Maven
2. Create an executable JAR
3. Install it to your system
4. Set up the `orgmf` command globally

### Manual Build (Optional)
```bash
# Build with Maven
mvn clean package

# Run directly
java -jar target/orgmf.jar organize --by=type
```

## Safety Features

1. **Preview Mode**: Always preview before executing with `preview` command
2. **Confirmation Prompt**: Asks for confirmation before moving files (unless `--yes` is used)
3. **Conflict Resolution**: Appends counter to duplicate filenames (e.g., `file_1.txt`, `file_2.txt`)
4. **Error Handling**: Comprehensive error handling with clear messages
5. **Non-Recursive**: Only processes files in the target directory, not subdirectories
6. **Hidden Files**: Skips hidden files to avoid system file issues

## Command Reference

### Commands
- `organize` - Organize files according to strategy
- `preview` - Show what would happen without making changes

### Options
- `--by=<strategy>` - Organization strategy: `type`, `date`, `size` (default: `type`)
- `--target=<path>` - Target directory (default: current directory)
- `--date-format=<format>` - Date format for date strategy (default: `yyyy-MM`)
- `--yes` - Auto-confirm without prompting
- `--help` - Show help message

## Design Principles

1. **Context-Aware Default**: Operates on current directory by default
2. **Frictionless**: Minimal typing required for common operations
3. **Predictable**: Follows Unix/Linux conventions
4. **Clear Feedback**: Always shows what directory is being organized
5. **Progressive Disclosure**: Simple commands work immediately, advanced options available

## Error Handling

The tool provides clear error messages for common issues:
- Directory doesn't exist
- No read/write permissions
- Invalid strategy or date format
- File move failures

All errors are logged with context to help users resolve issues quickly.

## Requirements

- Java 8 or higher
- Read/write permissions for target directories

## Tips

1. Always use `preview` first on important directories
2. Use `--yes` flag for automated scripts
3. Customize date formats for your needs (e.g., `yyyy-MM-dd` for daily organization)
4. The tool works best on flat directory structures
5. Subdirectories are left untouched (only direct files are organized)

## Use Cases

- Clean up Downloads folder
- Organize project files by type
- Archive files by date
- Sort large media collections
- Prepare files for backup
- Clean up desktop clutter

---

**Made with ❤️ for organized file systems**

