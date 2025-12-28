package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletResponse;

@RestController
public class CourseController {

	@Autowired
	private CourseService courseService;
	
	@PostMapping("/save")
	public Course courseSave(@RequestBody Course course ) {
		return courseService.courseSave(course);
	}
	
	@GetMapping("/excel")
	public void downloadExcel(HttpServletResponse response) throws Exception {
	
		response.setContentType("application/octet-stream");
		String headerKey="Content-Disposition";
		String headerValue ="attachment;filename=course.xls";
		response.setHeader(headerKey, headerValue);
		
		
		 courseService.downloadExcel(response);
	}
}
