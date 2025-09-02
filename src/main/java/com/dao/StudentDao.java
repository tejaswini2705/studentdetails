package com.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.entity.StudentEntity;
import com.repository.StudentRepository;

@Repository
public class StudentDao {
	@Autowired
	StudentRepository ds;
	
	public String postall(List<StudentEntity> a) 
	{
		ds.saveAll(a);
		return "SavedSuccessfully";
	}

	public List<StudentEntity> getDetails() {
		// TODO Auto-generated method stub
		return ds.findAll();
	}

	public String getUpdate(StudentEntity e, int h) {
		StudentEntity x=ds.findById(h).get();
		x.setName(e.getName());
		x.setAge(e.getAge());
		x.setAttendance(e.getAttendance());
		ds.save(x);
		return "UpdateSuccessfully";
	}

	public String getDelete(int h) {
		// TODO Auto-generated method stub
		ds.deleteById(h);;
		return "DeletedSuccessFully";
	}

	public List<Integer> getStuAttendance(int a) {
		// TODO Auto-generated method stub
		return ds.getStuAttendance(a);
	}


	

}
