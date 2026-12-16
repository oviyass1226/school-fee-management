
package com.school.backend.repository;

import com.school.backend.entity.FeeCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeeCategoryRepository
        extends JpaRepository<FeeCategory, Integer> {
}
