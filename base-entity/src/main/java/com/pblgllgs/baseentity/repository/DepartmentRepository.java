package com.pblgllgs.baseentity.repository;

import com.pblgllgs.baseentity.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department,Long> {
}
