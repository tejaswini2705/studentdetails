package com.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.entity.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity,Integer> {
	
	@Query(value="select s.attendance from StudentEntity s where s.rollNumber=:a")

	//public Integer getTax(@Param("a")int a);

	public List<Integer> getStuAttendance(@Param("a")int a);
	
	

}
