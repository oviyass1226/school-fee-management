# Assignment 3 — Git Fundamentals and Collaboration

## Question
1. Create a Git repository for a student record application and add a README file.
2. Create a feature branch, implement a small feature, commit the changes, and merge the branch.
3. Create a deliberate merge conflict using two branches and document how you resolved it.
4. Prepare a `.gitignore` suitable for a Java/Maven project.
5. Connect to a remote repository and demonstrate push and pull operations.

## Files
- `StudentRecordApp.java` — Student Record Java application (`Student` record, `findById` lookup, pass/fail display).
- `.gitignore` — Java/Maven ignore rules (`target/`, `*.class`, `*.jar`, IDE metadata, logs, OS files).
- `sample_output.txt` — captured terminal log of all Git workflow steps and program execution.
- `README.md` — assignment question, commands, and merge conflict resolution documentation.

## Compile and Run
From inside `Assignment3/`:
```powershell
javac --release 21 -d out StudentRecordApp.java
java -cp out StudentRecordApp
```

---

## Step-by-Step Git Workflow Summary

### 1. Initialize Repository & Add README
```bash
git init -b main
git add README.md StudentRecordApp.java
git commit -m "Initial commit: add StudentRecordApp and README"
```

### 2. Feature Branch, Commit & Merge
Implemented `findById(List<Student>, String)` on a feature branch and merged it back into `main`:
```bash
git checkout -b feature/search-by-id
# Implemented findById(...) in StudentRecordApp.java
git add StudentRecordApp.java
git commit -m "Add findById student search feature"
git checkout main
git merge --no-ff feature/search-by-id -m "Merge feature/search-by-id into main"
```

### 3. Deliberate Merge Conflict & Resolution
**How the conflict was created:**
1. Created `feature/banner-title` from `main` and changed the banner line to:
   `System.out.println("=== HCL Student Record System (2026) ===");`
2. Switched back to `main`, created `feature/pass-threshold-banner`, and changed the **same line** to:
   `System.out.println("=== Student Record System [Pass >= 50] ===");`
3. Merged `feature/banner-title` into `main` cleanly, then ran `git merge feature/pass-threshold-banner`, which produced:
   ```text
   Auto-merging StudentRecordApp.java
   CONFLICT (content): Merge conflict in StudentRecordApp.java
   Automatic merge failed; fix conflicts and then commit the result.
   ```
4. Git inserted conflict markers into `StudentRecordApp.java`:
   ```java
   <<<<<<< HEAD
           System.out.println("=== HCL Student Record System (2026) ===");
   =======
           System.out.println("=== Student Record System [Pass >= 50] ===");
   >>>>>>> feature/pass-threshold-banner
   ```

**How it was resolved:**
1. Inspected the conflicting hunks (`HEAD` vs `feature/pass-threshold-banner`).
2. Kept **both** enhancements by combining the 2026 release title and the `[Pass >= 50]` label into one line and removing all conflict markers (`<<<<<<<`, `=======`, `>>>>>>>`):
   ```java
   System.out.println("=== HCL Student Record System (2026) [Pass >= 50] ===");
   ```
3. Recompiled `StudentRecordApp.java` to verify syntax and runtime behavior.
4. Marked the conflict resolved and committed the merge:
   ```bash
   git add StudentRecordApp.java
   git commit -m "Resolve merge conflict: combine 2026 title and pass threshold"
   ```

### 4. Java/Maven `.gitignore`
Added `.gitignore` (committed via `git add .gitignore && git commit -m "Add Java/Maven .gitignore"`) to exclude compiled bytecode (`*.class`), Maven build artifacts (`target/`, `*.jar`, `*.war`), IDE files (`.idea/`, `.vscode/`, `.settings/`, `.project`, `.classpath`), and OS/JVM logs.

### 5. Remote Repository Push and Pull
Connected to the remote repository (`origin`) and demonstrated both `push` and `pull`:
```bash
git remote add origin <remote-repo-url>
git push -u origin main
# After a collaborator pushes a commit to origin/main:
git pull origin main
```
This Assignment 3 folder is also pushed to `https://github.com/oviyass1226/school-fee-management.git` (`main`).
