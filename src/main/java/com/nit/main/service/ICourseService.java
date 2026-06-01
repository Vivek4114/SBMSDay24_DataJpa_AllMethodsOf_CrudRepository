package com.nit.main.service;

import java.util.List;
import java.util.Optional;

import com.nit.main.entity.Course;

public interface ICourseService {

	
	public Optional<Course> add(Course course);
	
	public Iterable<Course> insertMulCourse(List<Course> li );
	
	public Optional<Course> findCourseById(Long id);
	
	public boolean checkExistCourse(Long id);
	
	public Iterable<Course> getAllCourse();
	
	public Iterable<Course> findSelectById(Iterable<Long> ids);
	
	public Long count();
	
	public void deleteById(Long id);
	
	public void deleteEntity(Course course);
	
	public void delMulById(Iterable<Long> ids);
	
	public void delMulEntityCourse(Iterable<Course> ids);
	
	public void deleteAll();

}
