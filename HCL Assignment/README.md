# HCL Assignment — Functional Programming, Modern Java & Git

## Assignment Questions

### Assignment 1
1. Create a `Student` class or `record` with student ID, name, and marks. Store at least ten students in a collection.
2. Use `Predicate` to filter students who scored 50 or above. Use `Function` to convert each student into a display string and `Consumer` to print the result.

### Assignment 2 — Modern Java (8–21)
1. Build a Stream pipeline to calculate the number of passed students, highest mark, and average mark.
2. Use `Optional` to safely handle a student search that may return no result.
3. Create a text-block based report and use a `switch` expression to map marks to grades.

### Assignment 3 — Git Fundamentals and Collaboration
1. Create a Git repository for a student record application and add a README file.
2. Create a feature branch, implement a small feature, commit the changes, and merge the branch.
3. Create a deliberate merge conflict using two branches and document how you resolved it.
4. Prepare a `.gitignore` suitable for a Java/Maven project.
5. Connect to a remote repository and demonstrate push and pull operations.

---

## Folder Structure

```text
HCL Assignment/
├── Assignment1/
│   ├── Student.java
│   ├── Assignment1App.java
│   ├── sample_output.txt
│   └── README.md
├── Assignment2/
│   ├── Assignment2App.java
│   ├── sample_output.txt
│   └── README.md
├── Assignment3/
│   ├── StudentRecordApp.java
│   ├── .gitignore
│   ├── sample_output.txt
│   └── README.md
├── Explanation.md
└── README.md
```

## How to Compile and Run

### Assignment 1
```powershell
javac --release 21 -d out/a1 "Assignment1/Student.java" "Assignment1/Assignment1App.java"
java -cp out/a1 Assignment1App
```

### Assignment 2
```powershell
javac --release 21 -d out/a2 "Assignment2/Assignment2App.java"
java -cp out/a2 Assignment2App
```

### Assignment 3
```powershell
javac --release 21 -d out/a3 "Assignment3/StudentRecordApp.java"
java -cp out/a3 StudentRecordApp
```
