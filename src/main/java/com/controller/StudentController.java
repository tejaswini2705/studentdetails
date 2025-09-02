package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.entity.StudentEntity;
import com.globalException.AgeNotFoundException;
import com.service.StudentService;
@RequestMapping(value="/Student")
@RestController
public class StudentController {
	
	@Autowired
	StudentService s;
	
	@PostMapping(value="/getPosted")
	public String postall(@RequestBody List<StudentEntity> a) throws AgeNotFoundException
	{
		return s.postall(a);
		
	}
	@GetMapping(value="/getStudentDetails")
	public List<StudentEntity> getDetails()
	{
		return s.getDetails();
	}
	@PutMapping(value="/getUpdate/{h}")
	public String getUpdate(@RequestBody StudentEntity e,@PathVariable int h)
	{
		return s.getUpdate(e,h);
	}
	@DeleteMapping(value="/getDeleted/{h}")
	public String getDelete(@PathVariable int h)
	{
		 return s.getDelete(h);
	//	return "Deleted Successfully";
	}
	@GetMapping(value="/getStudentAttendance/{a}")
	public List<Integer> getStuAttendance(@PathVariable int a )
	{
		return s.getStuAttendance(a);
	}
	

}
