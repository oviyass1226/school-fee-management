
package com.school.backend.entity;

import java.io.Serializable;
import java.util.Objects;

public class StudentParentId implements Serializable {

    private Integer studentId;
    private Integer parentId;

    public StudentParentId() {
    }

    public StudentParentId(Integer studentId, Integer parentId) {
        this.studentId = studentId;
        this.parentId = parentId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof StudentParentId)) return false;

        StudentParentId other = (StudentParentId) obj;

        return Objects.equals(studentId, other.studentId)
                && Objects.equals(parentId, other.parentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId, parentId);
    }
}
