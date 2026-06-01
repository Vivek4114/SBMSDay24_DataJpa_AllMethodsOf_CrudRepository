package com.nit.main.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.nit.main.entity.Course;
import com.nit.main.service.CourseService;

@Controller
public class CourseController {

	@Autowired
	CourseService service;

	public Optional<Course> addCourse(Course course) {

		return service.add(course);

	}

	public Iterable<Course> InserMultipleCourse(List<Course> courselist) {
		return service.insertMulCourse(courselist);
	}

	public Optional<Course> findCourseById(Long id) {
		return service.findCourseById(id);
	}

	public boolean checkExistById(Long id) {
		return service.checkExistCourse(id);

	}

	public Long count() {
		return service.count();

	}

	public Iterable<Course> getAllCourse() {
		return service.getAllCourse();
	}

	public Optional<Course> findSelectById(Long id) {
		return service.findCourseById(id);
	}

	// ----------------------------------------

	public void deleteById(Long id) {
		service.deleteById(id);
	}

	public void deleteAll() {
		service.deleteAll();
	}

	public void deleteMulRecord(Iterable<Long> ids) {
		service.delMulById(ids);

	}

	public void deleteCourse(Course course) {
		service.deleteEntity(course);

	}

	public void deleteCourseEntity(Iterable<Course> ids) {
		service.delMulEntityCourse(ids);
	}

}
