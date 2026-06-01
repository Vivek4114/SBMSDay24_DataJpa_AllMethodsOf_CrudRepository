package com.nit.main.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.nit.main.entity.Course;

@Repository
public interface CourseRepository extends CrudRepository<Course, Long> {


}
