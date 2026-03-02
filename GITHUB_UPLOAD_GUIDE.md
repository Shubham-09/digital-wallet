# 📤 How to Upload This Project to GitHub

This guide will walk you through uploading your Digital Wallet project to GitHub.

---

## 🎯 Prerequisites

Before you begin, ensure you have:

1. ✅ **Git installed** on your computer
   ```bash
   git --version
   # Should show: git version 2.x.x or higher
   ```
   If not installed, download from: https://git-scm.com/downloads

2. ✅ **GitHub account** created
   - Sign up at: https://github.com/signup

3. ✅ **Git configured** with your details
   ```bash
   git config --global user.name "Your Name"
   git config --global user.email "your.email@example.com"
   ```

---

## 📋 Step-by-Step Instructions

### Step 1: Initialize Git Repository (if not already done)

Open your terminal in the project directory and run:

```bash
cd /Users/shubhamchaturvedi/Workspace/digital-wallet
git init
```

**Expected output:**
```
Initialized empty Git repository in /Users/shubhamchaturvedi/Workspace/digital-wallet/.git/
```

---

### Step 2: Add All Files to Git

```bash
git add .
```

This stages all your files for commit (`.gitignore` will exclude unnecessary files).

---

### Step 3: Create Your First Commit

```bash
git commit -m "Initial commit: Digital Wallet Spring Boot Application"
```

**Expected output:**
```
[main (root-commit) abc1234] Initial commit: Digital Wallet Spring Boot Application
 XX files changed, XXX insertions(+)
```

---

### Step 4: Create a New Repository on GitHub

You have **two options**:

#### Option A: Using GitHub Website (Recommended for Beginners)

1. Go to: https://github.com/new
2. Fill in the repository details:
   - **Repository name**: `digital-wallet` (or your preferred name)
   - **Description**: "A full-stack digital wallet management system built with Spring Boot 4.0.3"
   - **Visibility**: Choose **Public** or **Private**
   - **⚠️ IMPORTANT**: Do NOT initialize with README, .gitignore, or license (since you already have these)
3. Click **"Create repository"**

#### Option B: Using GitHub CLI (Advanced)

If you have GitHub CLI installed:

```bash
gh repo create digital-wallet --public --source=. --remote=origin --description="Digital Wallet Spring Boot Application"
```

---

### Step 5: Connect Your Local Repository to GitHub

After creating the repository on GitHub, you'll see a URL like:
```
https://github.com/YOUR_USERNAME/digital-wallet.git
```

Run these commands (replace `YOUR_USERNAME` with your actual GitHub username):

```bash
git remote add origin https://github.com/YOUR_USERNAME/digital-wallet.git
```

Verify the remote was added:
```bash
git remote -v
```

**Expected output:**
```
origin  https://github.com/YOUR_USERNAME/digital-wallet.git (fetch)
origin  https://github.com/YOUR_USERNAME/digital-wallet.git (push)
```

---

### Step 6: Rename Branch to 'main' (if needed)

GitHub's default branch is now `main`. Check your current branch:

```bash
git branch
```

If it shows `master`, rename it:

```bash
git branch -M main
```

---

### Step 7: Push Your Code to GitHub

```bash
git push -u origin main
```

**Expected output:**
```
Enumerating objects: XX, done.
Counting objects: 100% (XX/XX), done.
Delta compression using up to X threads
Compressing objects: 100% (XX/XX), done.
Writing objects: 100% (XX/XX), XXX KiB | XXX MiB/s, done.
Total XX (delta X), reused 0 (delta 0)
To https://github.com/YOUR_USERNAME/digital-wallet.git
 * [new branch]      main -> main
Branch 'main' set up to track remote branch 'main' from 'origin'.
```

---

## 🎉 Success! Your Repository is Now on GitHub

Visit your repository at:
```
https://github.com/YOUR_USERNAME/digital-wallet
```

---

## 🔐 Authentication Methods

When pushing to GitHub, you'll need to authenticate. Choose one method:

### Method 1: Personal Access Token (Recommended)

1. Go to: https://github.com/settings/tokens
2. Click **"Generate new token"** → **"Generate new token (classic)"**
3. Give it a name: `digital-wallet-upload`
4. Select scopes: Check **`repo`** (full control of private repositories)
5. Click **"Generate token"**
6. **⚠️ IMPORTANT**: Copy the token immediately (you won't see it again!)
7. When prompted for password during `git push`, paste the token instead

### Method 2: SSH Keys (Advanced)

1. Generate SSH key:
   ```bash
   ssh-keygen -t ed25519 -C "your.email@example.com"
   ```
2. Add to SSH agent:
   ```bash
   eval "$(ssh-agent -s)"
   ssh-add ~/.ssh/id_ed25519
   ```
3. Copy public key:
   ```bash
   cat ~/.ssh/id_ed25519.pub
   # Copy the entire output
   ```
4. Add to GitHub: https://github.com/settings/ssh/new
5. Use SSH URL instead:
   ```bash
   git remote set-url origin git@github.com:YOUR_USERNAME/digital-wallet.git
   ```

### Method 3: GitHub CLI

Install GitHub CLI and authenticate:
```bash
brew install gh  # macOS
gh auth login
```

---

## 📝 Future Updates

After the initial upload, to push new changes:

```bash
# 1. Check status
git status

# 2. Add changed files
git add .

# 3. Commit with message
git commit -m "Description of changes"

# 4. Push to GitHub
git push
```

---

## 🌿 Working with Branches (Optional)

### Create a Development Branch

```bash
# Create and switch to new branch
git checkout -b develop

# Make changes, then commit
git add .
git commit -m "Add new feature"

# Push branch to GitHub
git push -u origin develop
```

### Merge Branch to Main

```bash
# Switch to main
git checkout main

# Merge develop into main
git merge develop

# Push updated main
git push
```

---

## 🔧 Useful Git Commands

| Command | Description |
|---------|-------------|
| `git status` | Check status of files |
| `git log --oneline` | View commit history |
| `git diff` | See unstaged changes |
| `git branch -a` | List all branches |
| `git pull` | Fetch and merge remote changes |
| `git clone <url>` | Clone repository from GitHub |
| `git remote -v` | View remote repositories |

---

## 🐛 Troubleshooting

### Error: "remote origin already exists"

```bash
git remote remove origin
git remote add origin https://github.com/YOUR_USERNAME/digital-wallet.git
```

### Error: "failed to push some refs"

```bash
# Pull remote changes first
git pull origin main --rebase

# Then push
git push -u origin main
```

### Error: "Support for password authentication was removed"

You need to use a **Personal Access Token** instead of your password. See [Method 1](#method-1-personal-access-token-recommended) above.

### Large Files Warning

If you get warnings about large files:
```bash
# Remove from staging
git rm --cached path/to/large/file

# Add to .gitignore
echo "path/to/large/file" >> .gitignore

# Commit and push
git commit -m "Remove large files"
git push
```

---

## 📦 What Gets Uploaded

Based on your `.gitignore`, these are **excluded** from GitHub:

- ❌ `target/` directory (compiled files)
- ❌ `.idea/` (IDE settings)
- ❌ `*.iml` (IntelliJ module files)
- ❌ `.vscode/` (VS Code settings)
- ❌ `.mvn/wrapper/maven-wrapper.jar`

These **will be uploaded**:

- ✅ Source code (`src/`)
- ✅ `pom.xml`
- ✅ `README.md`
- ✅ Maven wrapper scripts (`mvnw`, `mvnw.cmd`)
- ✅ Application properties
- ✅ Frontend files

---

## 🎨 Enhancing Your GitHub Repository

### Add Topics

On your GitHub repository page:
1. Click **⚙️ Settings** → **About** (gear icon)
2. Add topics: `spring-boot`, `java`, `h2-database`, `rest-api`, `digital-wallet`, `jpa`, `hibernate`

### Add a License

```bash
# Add MIT License
curl https://raw.githubusercontent.com/licenses/license-templates/master/templates/mit.txt > LICENSE

git add LICENSE
git commit -m "Add MIT License"
git push
```

### Create a .github Folder

Add GitHub-specific files:

```bash
mkdir -p .github
```

Create issue templates, pull request templates, etc.

---

## 📱 GitHub Desktop (Alternative)

If you prefer a GUI:

1. Download: https://desktop.github.com/
2. Install and sign in
3. File → Add Local Repository → Select your project folder
4. Publish repository to GitHub

---

## ✅ Verification Checklist

After uploading, verify:

- [ ] All source files are visible on GitHub
- [ ] README.md displays correctly on repository homepage
- [ ] No sensitive information (passwords, tokens) in code
- [ ] `.gitignore` is working (no `target/` or IDE files)
- [ ] Repository description is set
- [ ] License is added (if applicable)
- [ ] Topics/tags are added

---

## 🚀 Next Steps

1. **Enable GitHub Pages** (if you want to host documentation)
2. **Set up GitHub Actions** for CI/CD
3. **Add branch protection rules** for main branch
4. **Create a project board** for task management
5. **Invite collaborators** if working in a team

---

## 📞 Need Help?

- GitHub Docs: https://docs.github.com/
- Git Documentation: https://git-scm.com/doc
- GitHub Community: https://github.community/

---

**Happy Coding! 🎉**

