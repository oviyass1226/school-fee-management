
package com.school.backend.repository;

import com.school.backend.entity.StudentParent;
import com.school.backend.entity.StudentParentId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentParentRepository
        extends JpaRepository<StudentParent, StudentParentId> {

    List<StudentParent> findByStudentId(Integer studentId);

    List<StudentParent> findByParentId(Integer parentId);
}
