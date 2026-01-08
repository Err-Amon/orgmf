#!/bin/bash

# OrganizeMyFiles Installation Script for Unix/Linux/Mac
# This script installs orgmf as a global CLI tool

set -e

echo "===================================="
echo "  OrganizeMyFiles (orgmf) Installer"
echo "===================================="
echo ""

# Colors
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo -e "${RED}Error: Maven is not installed.${NC}"
    echo "Please install Maven first:"
    echo "  - macOS: brew install maven"
    echo "  - Ubuntu/Debian: sudo apt-get install maven"
    echo "  - Fedora: sudo dnf install maven"
    exit 1
fi

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo -e "${RED}Error: Java is not installed.${NC}"
    echo "Please install Java 8 or higher first."
    exit 1
fi

echo -e "${YELLOW}Building project...${NC}"
mvn clean package

if [ ! -f "target/orgmf.jar" ]; then
    echo -e "${RED}Error: Build failed. JAR file not found.${NC}"
    exit 1
fi

echo -e "${GREEN}✓ Build successful${NC}"
echo ""

# Determine installation directory
INSTALL_DIR="$HOME/.local/bin"

# Create installation directory if it doesn't exist
if [ ! -d "$INSTALL_DIR" ]; then
    echo -e "${YELLOW}Creating directory: $INSTALL_DIR${NC}"
    mkdir -p "$INSTALL_DIR"
fi

# Copy JAR to installation directory
JAR_LOCATION="$INSTALL_DIR/orgmf.jar"
echo -e "${YELLOW}Installing JAR to: $JAR_LOCATION${NC}"
cp target/orgmf.jar "$JAR_LOCATION"

# Create wrapper script
SCRIPT_LOCATION="$INSTALL_DIR/orgmf"
echo -e "${YELLOW}Creating executable script: $SCRIPT_LOCATION${NC}"

cat > "$SCRIPT_LOCATION" << 'EOF'
#!/bin/bash
java -jar "$HOME/.local/bin/orgmf.jar" "$@"
EOF

# Make script executable
chmod +x "$SCRIPT_LOCATION"

echo -e "${GREEN}✓ Installation complete${NC}"
echo ""

# Check if directory is in PATH
if [[ ":$PATH:" != *":$INSTALL_DIR:"* ]]; then
    echo -e "${YELLOW}⚠ Warning: $INSTALL_DIR is not in your PATH${NC}"
    echo ""
    echo "To use 'orgmf' from anywhere, add this line to your shell configuration:"
    echo ""
    
    # Detect shell
    if [ -n "$ZSH_VERSION" ]; then
        SHELL_CONFIG="~/.zshrc"
    elif [ -n "$BASH_VERSION" ]; then
        SHELL_CONFIG="~/.bashrc"
    else
        SHELL_CONFIG="~/.profile"
    fi
    
    echo "  echo 'export PATH=\"\$HOME/.local/bin:\$PATH\"' >> $SHELL_CONFIG"
    echo "  source $SHELL_CONFIG"
    echo ""
else
    echo -e "${GREEN}✓ Installation directory is in PATH${NC}"
fi

echo ""
echo "===================================="
echo -e "${GREEN}Installation successful!${NC}"
echo "===================================="
echo ""
echo "Usage examples:"
echo "  orgmf organize --by=type"
echo "  orgmf preview --by=date"
echo "  orgmf organize --target=/path/to/folder --by=size"
echo "  orgmf --help"
echo ""