package com.crud.crudoperation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.crud.crudoperation.model.Student;

public interface StudentRepo extends JpaRepository<Student, Integer> {

}
