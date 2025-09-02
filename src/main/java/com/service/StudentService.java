package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dao.StudentDao;
import com.entity.StudentEntity;
import com.globalException.AgeNotFoundException;

@Service
public class StudentService {
	
	@Autowired
	StudentDao d;
	
	
	public String postall(List<StudentEntity> a) throws AgeNotFoundException
	{
		
		boolean b=a.stream().anyMatch(x->x.getAge()<18);
		if(b==true)
		{
			throw new AgeNotFoundException("Age Should be greater than 18");
		}
		
	   return d.postall(a);
		
	}


	public List<StudentEntity> getDetails() {
		return d.getDetails();
	}


	public String getUpdate(StudentEntity e, int h) {
		return d.getUpdate(e,h);
	}


	public String getDelete(int h) {
		// TODO Auto-generated method stub
		return d.getDelete(h);
	}


	public List<Integer> getStuAttendance(int a) {
		// TODO Auto-generated method stub
		return d.getStuAttendance(a);
	}

}
