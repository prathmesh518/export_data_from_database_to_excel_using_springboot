package com.example.demo;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;



@Repository
public class CourseDao {

	
	@Autowired
	private CourseRepository courseRepository;
	

	public Course courseSave(Course course) {
		// TODO Auto-generated method stub
		return courseRepository.save(course);
	}
}
