
package com.school.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "student_parents")
@IdClass(StudentParentId.class)
public class StudentParent {

    @Id
    @Column(name = "student_id")
    private Integer studentId;

    @Id
    @Column(name = "parent_id")
    private Integer parentId;

    @Column(name = "relationship", length = 30)
    private String relationship;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", insertable = false, updatable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id", insertable = false, updatable = false)
    private Parent parent;

    public StudentParent() {
    }

    public Integer getStudentId() {
        return studentId;
    }

    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }

    public Integer getParentId() {
        return parentId;
    }

    public void setParentId(Integer parentId) {
        this.parentId = parentId;
    }

    public String getRelationship() {
        return relationship;
    }

    public void setRelationship(String relationship) {
        this.relationship = relationship;
    }

    public Student getStudent() {
        return student;
    }

    public Parent getParent() {
        return parent;
    }
}
