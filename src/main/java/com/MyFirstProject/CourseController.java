package com.MyFirstProject;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseController {
	
	@RequestMapping("/courses")
	public List<Course> retriveAllCourses(){  // here <Course> is the class name.
		return Arrays.asList(
				
				new Course (1,"Learn AWS","Josh"),
				new Course (2,"Learn DevOps","DevTools"),
				new Course (2,"Learn Azure","Cloud Service")
				);
	}

}


// Arrays.asList  ==>The asList()method of java.util.Arrays class is used to return a fixed-size list backed by the specified array.

// @RequestMapping is used for on which path or url we what to show this output
// by default port is 8080 so localhost/8080/courses