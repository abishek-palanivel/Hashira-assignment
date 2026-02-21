# Submission Guide

## GitHub Repository Setup

Your repository: https://github.com/abishek-palanivel/Hashira-assignment

## Commands to Push Code

```bash
# Initialize git (if not already done)
git init

# Add your GitHub repository as remote
git remote add origin https://github.com/abishek-palanivel/Hashira-assignment.git

# Add all files
git add .

# Commit with a meaningful message
git commit -m "Add Shamir Secret Sharing implementation with test cases"

# Push to GitHub
git push -u origin main
```

If you encounter issues with the branch name, try:
```bash
git branch -M main
git push -u origin main
```

## Files to Submit

✅ All files are ready in your workspace:
- `src/main/java/com/shamir/ShamirSecretSharing.java` - Main implementation
- `pom.xml` - Maven configuration
- `testcase1.json` - First test case
- `testcase2.json` - Second test case
- `README.md` - Complete documentation
- `OUTPUT.md` - Formatted outputs
- `.gitignore` - Git ignore rules

## Form Submission

Submit the form at: https://forms.office.com/r/x3bDEaKk1b

Include:
1. **GitHub Link**: https://github.com/abishek-palanivel/Hashira-assignment
2. **Output for Test Case 1**: 3
3. **Output for Test Case 2**: -6290016743746469796
4. **Feedback**: See README.md for detailed feedback

## Quick Verification

Before submitting, verify:
- [ ] Code compiles: `mvn clean compile`
- [ ] Code runs: `mvn exec:java`
- [ ] All files are committed to GitHub
- [ ] README.md is visible on GitHub
- [ ] Test case JSON files are included
