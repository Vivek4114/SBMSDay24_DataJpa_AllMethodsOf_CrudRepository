package com.nit.main.runner;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.nit.main.controller.CourseController;
import com.nit.main.entity.Course;

@Component
public class CourseRunner implements CommandLineRunner {

    

	@Autowired
	CourseController controller;

    

	@Override
	public void run(String... args) throws Exception {

		Scanner sc = new Scanner(System.in);
		int choice = 0;

		do {
			System.out.println("1.Insert one course");
			System.out.println("2.Insert multiple courses");
			System.out.println("3.Find course by ID");
			System.out.println("4.Check existence");
			System.out.println("5.Find all courses");
			System.out.println("6.Find selected courses by IDs");
			System.out.println("7.Count total courses");
			System.out.println("8.Delete course by ID");
			System.out.println("9.Delete using entity object");
			System.out.println("10.Delete multiple by IDs");
			System.out.println("11.Delete multiple by entity list");
			System.out.println("12.Delete all courses");
			System.out.println("13.Exit");
			System.out.println("================================================================");

			choice = Integer.parseInt(sc.nextLine());

			switch (choice) {
			case 1: {
				System.out.println("========================Insert Operation===================");

				System.out.println("Enter the Course Name  : ");
				String cName = sc.nextLine();
				System.out.println("Enter The Trainer Name : ");
				String tName = sc.nextLine();

				System.out.println("Enter The Course Duration : ");
				int duration = Integer.parseInt(sc.nextLine());
				System.out.println("Enter The Course Fee : ");
				Double fee = Double.parseDouble(sc.nextLine());
				LocalDate ldate = LocalDate.now();

				Course course = new Course(cName, tName, duration, fee, ldate);
				Optional<Course> course2 = controller.addCourse(course);

				if (course2.isPresent()) {
					System.out.println("course Saved Successfully With id : " + course.getId());
					System.out.println(course2.get());

				} else {
					System.out.println("in the data Base there is not record is found");

				}
			}
				break;
			case 2: {
				System.out.println("Enter how many want to enter the Course");
				int courseCount = Integer.parseInt(sc.nextLine());
				List<Course> cList = new ArrayList<Course>();

				for (int i = 1; i <= courseCount; i++) {
					System.out.println("Enter the Course Name  : ");
					String cName = sc.nextLine();
					System.out.println("Enter The Trainer Name : ");
					String tName = sc.nextLine();
					System.out.println("Enter The Course Duration : ");
					int duration = Integer.parseInt(sc.nextLine());
					System.out.println("Enter The Course Fee : ");
					Double fee = Double.parseDouble(sc.nextLine());
					LocalDate ldate = LocalDate.now();
					Course course = new Course(cName, tName, duration, fee, ldate);
					cList.add(course);
				}

				controller.InserMultipleCourse(cList);

			}
				break;
			case 3: {
				System.out.println("Enter The course Id : ");

				long id = Long.parseLong(sc.nextLine());
				Optional<Course> coursee = controller.findCourseById(id);

				if (coursee.isPresent()) {
					System.out.println("Record is Found : \n" + coursee.get());
				}

			}
				break;
			case 4: {
				System.out.println("Enter The course Id : ");

				long id = Long.parseLong(sc.nextLine());
				boolean checkExistById = controller.checkExistById(id);
				if (checkExistById) {
					System.out.println("Course is Available");
				} else {
					System.out.println("Course is not Available");
				}

			}
				break;
			case 5: {

				Iterable<Course> allCourse = controller.getAllCourse();
				if (allCourse == null) {

					System.out.println("no Record is Found");
				} else {

					allCourse.forEach(System.out::println);

				}

			}
				break;
			case 6: {
				System.out.println("Enter The course Id : ");

				long ids = Long.parseLong(sc.nextLine());
				Optional<Course> courseById = controller.findCourseById(ids);
				Course course = courseById.get();
				System.out.println(course);

			}
				break;
			case 7: {
				Long count = controller.count();

				System.out.println("Total Record is : " + count);

			}
				break;
			case 8: {
				System.out.println("Enter The course Id : ");

				long ids = Long.parseLong(sc.nextLine());
				controller.deleteById(ids);
				System.out.println("your record is Deleted Successfully with Id : " + ids);
			}
				break;
			case 9: {
				System.out.println("Enter the Course Name  : ");
				String cName = sc.nextLine();
				System.out.println("Enter The Trainer Name : ");
				String tName = sc.nextLine();
				System.out.println("Enter The Course Duration : ");
				int duration = Integer.parseInt(sc.nextLine());
				System.out.println("Enter The Course Fee : ");
				Double fee = Double.parseDouble(sc.nextLine());
				LocalDate ldate = LocalDate.now();
				Course course = new Course(cName, tName, duration, fee, ldate);
				controller.deleteCourse(course);

			}
				break;
			case 10: {

				List<Long> li = new ArrayList<Long>();
				int counts = Integer.parseInt(sc.nextLine());

				for (int i = 1; i <= counts; i++) {

					Long ids = Long.parseLong(sc.nextLine());
					li.add(ids);
				}

				controller.deleteMulRecord(li);

			}
				break;
			case 11: {
				System.out.println("Enter how many want to enter the Course");
				int courseCount = Integer.parseInt(sc.nextLine());
				List<Course> cList = new ArrayList<Course>();

				for (int i = 1; i <= courseCount; i++) {
					System.out.println("Enter the Course Name  : ");
					String cName = sc.nextLine();
					System.out.println("Enter The Trainer Name : ");
					String tName = sc.nextLine();
					System.out.println("Enter The Course Duration : ");
					int duration = Integer.parseInt(sc.nextLine());
					System.out.println("Enter The Course Fee : ");
					Double fee = Double.parseDouble(sc.nextLine());
					LocalDate ldate = LocalDate.now();
					Course course = new Course(cName, tName, duration, fee, ldate);
					cList.add(course);
				}

				controller.deleteCourseEntity(cList);

			}
				break;
			case 12: {

				controller.deleteAll();

			}
				break;
			case 13: {
				System.out.println("Thank you For useing our Application");

			}
				break;

			default:
				System.out.println("enter Valid Choice");
				break;
			}

		} while (choice != 13);

		sc.close();

	}

}
