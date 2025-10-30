package com.springApi.LearingRestAPIs.repository;

import com.springApi.LearingRestAPIs.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository  extends JpaRepository<Student,Long>
{

}
