
package com.student;

class Student {

    private int studentId;
    private String studentName;
    private String department;
    private int semester;

    private double subject1Marks;
    private double subject2Marks;
    private double subject3Marks;

    public int getStudentId() {
    return studentId;
}

public String getStudentName() {
    return studentName;
}

public String getDepartment() {
    return department;
}

public int getSemester() {
    return semester;
}

public double getSubject1Marks() {
    return subject1Marks;
}

public double getSubject2Marks() {
    return subject2Marks;
}

public double getSubject3Marks() {
    return subject3Marks;
}

public double getTotalMarks() {
    return subject1Marks + subject2Marks + subject3Marks;
}

public double getPercentage() {
    return getTotalMarks() / 3;
}

public Student(int studentId, String studentName,
               String department, int semester,
               double subject1Marks,
               double subject2Marks,
               double subject3Marks) {

    this.studentId = studentId;
    this.studentName = studentName;
    this.department = department;
    this.semester = semester;
    this.subject1Marks = subject1Marks;
    this.subject2Marks = subject2Marks;
    this.subject3Marks = subject3Marks;
}
}
