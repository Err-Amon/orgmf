@echo off
REM OrganizeMyFiles Installation Script for Windows

echo ====================================
echo   OrganizeMyFiles (orgmf) Installer
echo ====================================
echo.

REM Check if Maven is installed
where mvn >nul 2>nul
if %errorlevel% neq 0 (
    echo Error: Maven is not installed.
    echo Please install Maven from https://maven.apache.org/download.cgi
    exit /b 1
)

REM Check if Java is installed
where java >nul 2>nul
if %errorlevel% neq 0 (
    echo Error: Java is not installed.
    echo Please install Java 8 or higher from https://adoptium.net/
    exit /b 1
)

echo Building project...
call mvn clean package

if not exist "target\orgmf.jar" (
    echo Error: Build failed. JAR file not found.
    exit /b 1
)

echo Build successful
echo.

REM Create installation directory
set INSTALL_DIR=%USERPROFILE%\.orgmf
if not exist "%INSTALL_DIR%" (
    echo Creating directory: %INSTALL_DIR%
    mkdir "%INSTALL_DIR%"
)

REM Copy JAR
echo Installing JAR to: %INSTALL_DIR%\orgmf.jar
copy /Y "target\orgmf.jar" "%INSTALL_DIR%\orgmf.jar" >nul

REM Create batch wrapper script
set SCRIPT_LOCATION=%INSTALL_DIR%\orgmf.bat
echo Creating executable script: %SCRIPT_LOCATION%

(
echo @echo off
echo java -jar "%%USERPROFILE%%\.orgmf\orgmf.jar" %%*
) > "%SCRIPT_LOCATION%"

echo Installation complete
echo.

REM Check if directory is in PATH
echo %PATH% | find /i "%INSTALL_DIR%" >nul
if %errorlevel% neq 0 (
    echo.
    echo WARNING: %INSTALL_DIR% is not in your PATH
    echo.
    echo To use 'orgmf' from anywhere, you need to add it to your PATH:
    echo.
    echo 1. Press Win + X, then click "System"
    echo 2. Click "Advanced system settings"
    echo 3. Click "Environment Variables"
    echo 4. Under "User variables", find and edit "Path"
    echo 5. Click "New" and add: %INSTALL_DIR%
    echo 6. Click OK on all dialogs
    echo 7. Restart your command prompt
    echo.
    echo Or run this command in an Administrator PowerShell:
    echo [Environment]::SetEnvironmentVariable^("Path", $env:Path + ";%INSTALL_DIR%", "User"^)
    echo.
)

echo ====================================
echo Installation successful!
echo ====================================
echo.
echo Usage examples:
echo   orgmf organize --by=type
echo   orgmf preview --by=date
echo   orgmf organize --target=C:\Users\YourName\Downloads --by=size
echo   orgmf --help
echo.
pause