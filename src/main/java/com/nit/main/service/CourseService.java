package com.nit.main.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.nit.main.SbmsDay24DataJpaAllMethodsOfCrudRepositoryApplication;
import com.nit.main.controller.CourseController;
import com.nit.main.entity.Course;
import com.nit.main.repository.CourseRepository;

@Service
public class CourseService implements ICourseService {

	@Autowired
	CourseRepository repository;

 


	@Override
	public Optional<Course> add(Course course) {
		
			Course save = repository.save(course);
			return Optional.of(save);
//		} else {
//
//			System.out.println("the id is Given Exist");
//			return Optional.empty();
//			// throw new RuntimeException("this id already Exist");
//		}

	}

	@Override
	public Iterable<Course> insertMulCourse(List<Course> li) {

		if (!li.isEmpty()) {

			Iterable<Course> saveAll = repository.saveAll(li);
			return saveAll;
		} else {
			throw new RuntimeException("This List does not have any course");
		}
	}

	@Override
	public Optional<Course> findCourseById(Long id) {

		Optional<Course> byId = repository.findById(id);

		if (byId.isEmpty()) {
			return Optional.empty();
		}

		return byId;
	}

	@Override
	public boolean checkExistCourse(Long id) {
		boolean existsById = repository.existsById(id);

		return existsById;
	}

	@Override
	public Iterable<Course> getAllCourse() {

		if (repository.count() > 0) {
			return repository.findAll();
		} else {
		
			System.out.println("Course is not Availbe");
			return null;

		}

	}

	@Override
	public Iterable<Course> findSelectById(Iterable<Long> ids) {

		return repository.findAllById(ids);
	}

	@Override
	public Long count() {
		long count = repository.count();
		if (count > 0) {
			return count;
		} else {
			System.out.println("in the Table don't have any records");
			return 0L;
		}
	}

	@Override
	public void deleteById(Long id) {
		if (repository.existsById(id))
			repository.deleteById(id);
		else
			System.out.println("id is does not exist");
	}

	@Override
	public void deleteEntity(Course course) {
		if (repository.existsById(course.getId()))
			repository.delete(course);
		else {
			System.out.println("the Record is not Available");
		}

	}

	@Override
	public void delMulById(Iterable<Long> ids) {

		repository.deleteAllById(ids);

	}

	@Override
	public void delMulEntityCourse(Iterable<Course> ids) {

		repository.deleteAll(ids);

	}

	@Override
	public void deleteAll() {

		if (repository.count() > 0)
			repository.deleteAll();
		else
			System.out.println("Record is not availble");

	}

}
