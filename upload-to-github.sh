#!/bin/bash

# Digital Wallet - GitHub Upload Script
# This script automates the initial Git setup and push to GitHub

set -e  # Exit on error

echo "🚀 Digital Wallet - GitHub Upload Script"
echo "========================================"
echo ""

# Colors for output
GREEN='\033[0;32m'
BLUE='\033[0;34m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m' # No Color

# Check if git is installed
if ! command -v git &> /dev/null; then
    echo -e "${RED}❌ Error: Git is not installed!${NC}"
    echo "Please install Git from: https://git-scm.com/downloads"
    exit 1
fi

echo -e "${GREEN}✅ Git is installed${NC}"
echo ""

# Get GitHub username
echo -e "${BLUE}Please enter your GitHub username:${NC}"
read -r GITHUB_USERNAME

if [ -z "$GITHUB_USERNAME" ]; then
    echo -e "${RED}❌ GitHub username cannot be empty!${NC}"
    exit 1
fi

# Get repository name (with default)
echo -e "${BLUE}Enter repository name (default: digital-wallet):${NC}"
read -r REPO_NAME
REPO_NAME=${REPO_NAME:-digital-wallet}

echo ""
echo -e "${YELLOW}Repository will be created at:${NC}"
echo "https://github.com/$GITHUB_USERNAME/$REPO_NAME"
echo ""

# Confirm
echo -e "${BLUE}Continue? (y/n):${NC}"
read -r CONFIRM
if [ "$CONFIRM" != "y" ] && [ "$CONFIRM" != "Y" ]; then
    echo "Aborted."
    exit 0
fi

echo ""
echo "===================================="
echo "Starting Git initialization..."
echo "===================================="
echo ""

# Initialize git if not already initialized
if [ ! -d .git ]; then
    echo -e "${BLUE}📁 Initializing Git repository...${NC}"
    git init
    echo -e "${GREEN}✅ Git initialized${NC}"
else
    echo -e "${YELLOW}⚠️  Git already initialized${NC}"
fi

# Check if remote already exists
if git remote | grep -q "^origin$"; then
    echo -e "${YELLOW}⚠️  Remote 'origin' already exists. Removing it...${NC}"
    git remote remove origin
fi

# Add remote
echo -e "${BLUE}🔗 Adding remote repository...${NC}"
git remote add origin "https://github.com/$GITHUB_USERNAME/$REPO_NAME.git"
echo -e "${GREEN}✅ Remote added${NC}"

# Add all files
echo -e "${BLUE}📝 Staging files...${NC}"
git add .
echo -e "${GREEN}✅ Files staged${NC}"

# Create initial commit
echo -e "${BLUE}💾 Creating initial commit...${NC}"
git commit -m "Initial commit: Digital Wallet Spring Boot Application" || {
    echo -e "${YELLOW}⚠️  No changes to commit or commit already exists${NC}"
}

# Rename branch to main
echo -e "${BLUE}🌿 Renaming branch to 'main'...${NC}"
git branch -M main
echo -e "${GREEN}✅ Branch renamed to main${NC}"

echo ""
echo "===================================="
echo "✅ Local setup complete!"
echo "===================================="
echo ""
echo -e "${YELLOW}📋 NEXT STEPS:${NC}"
echo ""
echo "1. Create a new repository on GitHub:"
echo "   👉 https://github.com/new"
echo ""
echo "   Repository settings:"
echo "   - Name: $REPO_NAME"
echo "   - Description: A full-stack digital wallet management system built with Spring Boot"
echo "   - Visibility: Choose Public or Private"
echo "   - ⚠️ DO NOT initialize with README, .gitignore, or license"
echo ""
echo "2. After creating the repository, push your code:"
echo -e "   ${GREEN}git push -u origin main${NC}"
echo ""
echo "3. You'll be prompted for authentication."
echo "   Use a Personal Access Token (not your password)."
echo "   Generate token at: https://github.com/settings/tokens"
echo ""
echo -e "${BLUE}For detailed instructions, see: GITHUB_UPLOAD_GUIDE.md${NC}"
echo ""
echo "===================================="
echo "Ready to push? Run:"
echo -e "${GREEN}git push -u origin main${NC}"
echo "===================================="

