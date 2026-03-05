# GitHub Setup Guide for Java Calculator Project

## ✅ What's Been Done So Far:
1. ✅ Git repository initialized
2. ✅ Git configured with your credentials:
   - Username: `kevinkipruto`
   - Email: `kevinkipruto@gmail.com`
3. ✅ All files added to Git
4. ✅ Initial commit created with comprehensive message

## 📋 Next Steps to Login to GitHub:

### Option 1: Create New Repository on GitHub.com (Recommended)

1. **Go to GitHub.com**:
   - Open your browser and go to: https://github.com
   - Log in with your credentials:
     - Username: `kevinkipruto`
     - Password: [your GitHub password]

2. **Create a New Repository**:
   - Click the "+" icon in the top-right corner
   - Select "New repository"
   - Repository name: `java-calculator` (or any name you prefer)
   - Description: "A comprehensive Java calculator program with command-line interface"
   - Choose **Public** or **Private** (Public is free)
   - **DO NOT** initialize with README, .gitignore, or license (we already have these)
   - Click "Create repository"

3. **Connect Your Local Repository**:
   After creating the repository, GitHub will show you commands. Use these:

   ```bash
   git remote add origin https://github.com/kevinkipruto/java-calculator.git
   git branch -M main
   git push -u origin main
   ```

### Option 2: Using GitHub Desktop (Easier)

1. **Download GitHub Desktop**:
   - Go to: https://desktop.github.com/
   - Download and install GitHub Desktop

2. **Login to GitHub Desktop**:
   - Open GitHub Desktop
   - Sign in with your GitHub credentials
   - Username: `kevinkipruto`
   - Password: [your GitHub password]

3. **Add Your Repository**:
   - Click "File" → "Add Local Repository"
   - Browse to: `C:\Users\Administrator\Documents\Cline\Test1\Test1`
   - Click "Add Repository"

4. **Publish to GitHub**:
   - Click "Publish repository" in the top-right
   - Name: `java-calculator`
   - Description: "A comprehensive Java calculator program"
   - Choose visibility (Public/Private)
   - Click "Publish Repository"

### Option 3: Using Command Line (Advanced)

If you prefer command line, you'll need to:

1. **Install GitHub CLI** (optional but helpful):
   ```powershell
   winget install --id GitHub.cli
   ```

2. **Login to GitHub via CLI**:
   ```powershell
   gh auth login
   ```
   - Follow the prompts to authenticate

3. **Create and Push Repository**:
   ```powershell
   gh repo create java-calculator --public --source=. --remote=origin --push
   ```

## 🔐 GitHub Authentication Methods:

### Personal Access Token (PAT) - Most Secure
If you use two-factor authentication, you'll need a PAT:

1. **Generate PAT**:
   - Go to: https://github.com/settings/tokens
   - Click "Generate new token"
   - Give it a name: "Java Calculator Project"
   - Select scopes: `repo` (full control of private repositories)
   - Click "Generate token"
   - **Copy the token** (you won't see it again!)

2. **Use PAT for Git**:
   When Git asks for password, use the PAT instead of your regular password.

### SSH Key Authentication (Alternative)
If you prefer SSH:
1. Generate SSH key: `ssh-keygen -t ed25519 -C "kevinkipruto@gmail.com"`
2. Add public key to GitHub: https://github.com/settings/keys
3. Use SSH URL: `git@github.com:kevinkipruto/java-calculator.git`

## 🚀 Quick Commands to Run:

After creating the repository on GitHub, run these commands in your project directory:

```powershell
cd "C:\Users\Administrator\Documents\Cline\Test1\Test1"

# Add remote repository (use your actual repository URL)
git remote add origin https://github.com/kevinkipruto/java-calculator.git

# Rename branch to main (GitHub's default)
git branch -M main

# Push to GitHub
git push -u origin main
```

## 📁 What Will Be Uploaded:
- `src/Calculator.java` - Core calculator logic
- `src/App.java` - User interface
- `TestCalculator.java` - Test program
- `README.md` - Project documentation
- `INSTRUCTIONS.md` - Usage instructions
- `INSTALL_JAVA.md` - Java installation guide
- `QUICK_TEST_GUIDE.html` - Visual testing guide
- `run_calculator.bat` & `run_calculator.ps1` - Execution scripts
- `.vscode/settings.json` - VS Code configuration
- Compiled `.class` files in `bin/` directory

## 🔧 Troubleshooting:

### If Git asks for credentials:
- Use your GitHub username: `kevinkipruto`
- Use your GitHub password (or Personal Access Token if 2FA is enabled)

### If you get "remote origin already exists":
```powershell
git remote remove origin
git remote add origin https://github.com/kevinkipruto/java-calculator.git
```

### If push is rejected:
```powershell
git pull origin main --allow-unrelated-histories
git push -u origin main
```

## 🌐 View Your Repository Online:
Once pushed, your repository will be available at:
`https://github.com/kevinkipruto/java-calculator`

## 📞 Need Help?
- GitHub Docs: https://docs.github.com
- Git Handbook: https://guides.github.com/introduction/git-handbook/
- Contact GitHub Support: https://support.github.com

Your Java calculator project is ready to be shared on GitHub! 🎉