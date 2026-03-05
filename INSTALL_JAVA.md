# Installing Java on Windows

Since Java is not currently installed on your system, here are the steps to install it:

## Option 1: Install Java via Chocolatey (Package Manager - Recommended)

1. **Open PowerShell as Administrator**:
   - Press `Windows + X`
   - Select "Windows PowerShell (Admin)" or "Terminal (Admin)"

2. **Install Chocolatey (if not already installed)**:
   ```powershell
   Set-ExecutionPolicy Bypass -Scope Process -Force; [System.Net.ServicePointManager]::SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072; iex ((New-Object System.Net.WebClient).DownloadString('https://community.chocolatey.org/install.ps1'))
   ```

3. **Install Java JDK**:
   ```powershell
   choco install openjdk -y
   ```

4. **Verify installation**:
   ```powershell
   java -version
   ```

## Option 2: Manual Installation

1. **Download Java JDK**:
   - Go to: https://adoptium.net/temurin/releases/
   - Download the latest JDK for Windows (e.g., "Eclipse Temurin JDK 21")

2. **Run the installer**:
   - Double-click the downloaded `.msi` file
   - Follow the installation wizard
   - Make sure to check "Add to PATH" during installation

3. **Verify installation**:
   - Open a new Command Prompt or PowerShell
   - Type: `java -version`
   - You should see Java version information

## Option 3: Use VS Code's Built-in Java Support

Since you're using VS Code, you can try:

1. **Open VS Code**
2. **Install Java Extension Pack**:
   - Press `Ctrl+Shift+X` to open Extensions
   - Search for "Java Extension Pack"
   - Click Install

3. **VS Code might prompt you to install Java**:
   - If it detects Java files without Java installed
   - It may offer to install a Java runtime for you

## Option 4: Quick Test Without Full Installation

If you just want to test the calculator quickly, you can:

1. **Use the VS Code Java Extension**:
   - Install "Java Extension Pack" from Extensions
   - Open `src/App.java`
   - Click the "Run" button above the `main` method
   - VS Code may automatically download and configure a Java runtime

## After Installation

Once Java is installed:

1. **Test the calculator**:
   ```powershell
   cd "C:\Users\Administrator\Documents\Cline\Test1\Test1"
   .\run_calculator.bat
   ```

2. **Or use the PowerShell script**:
   ```powershell
   cd "C:\Users\Administrator\Documents\Cline\Test1\Test1"
   .\run_calculator.ps1
   ```

3. **Or run directly in VS Code**:
   - Open `src/App.java`
   - Click the "Run" button (▶️) above `public static void main`
   - Or press `F5` to debug

## Troubleshooting

If you still have issues:

1. **Check PATH**:
   ```powershell
   echo $env:PATH
   ```
   Look for Java installation paths

2. **Restart VS Code** after Java installation

3. **Restart your computer** if Java commands still don't work

## Quick Verification

After installing Java, run this command to verify:
```powershell
java -version
javac -version
```

You should see version information for both commands.

## Need Help?

If you encounter any issues during installation, you can:
1. Check the official documentation: https://adoptium.net/installation/
2. Search for "Java installation issues Windows" online
3. Try the VS Code Java extension method (Option 3) which is often the easiest