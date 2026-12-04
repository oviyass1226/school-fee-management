# SSH Key & New GitHub Repository Setup Guide

> **Note:** No SSH keys currently exist in `%USERPROFILE%\.ssh`, and `gh` CLI is not installed in this environment. Follow the commands below with your GitHub account to generate an SSH key and push to a new GitHub repository.

## 1. Generate an ED25519 SSH Key
```powershell
ssh-keygen -t ed25519 -C "oviyass1226@gmail.com"
```
Press **Enter** to save to the default path (`$env:USERPROFILE\.ssh\id_ed25519`).

## 2. Start `ssh-agent` and Add Your Key
```powershell
Get-Service ssh-agent | Set-Service -StartupType Automatic
Start-Service ssh-agent
ssh-add "$env:USERPROFILE\.ssh\id_ed25519"
```

## 3. Add Public Key to GitHub
Copy the public key and add it under **GitHub → Settings → SSH and GPG keys → New SSH key**:
```powershell
Get-Content "$env:USERPROFILE\.ssh\id_ed25519.pub" | Set-Clipboard
```

## 4. Test SSH Authentication
```powershell
ssh -T git@github.com
```
Expected response: `Hi <username>! You've successfully authenticated, but GitHub does not provide shell access.`

## 5. Push to a New GitHub Repository via SSH
After creating a new empty repository on GitHub (for example `monthly-usage-analyser`):
```powershell
git init -b main
git add MonthlyUsageAnalyser.java
git commit -m "Initial commit: Monthly Usage Analyser"
git remote add origin git@github.com:oviyass1226/monthly-usage-analyser.git
git push -u origin main
```
