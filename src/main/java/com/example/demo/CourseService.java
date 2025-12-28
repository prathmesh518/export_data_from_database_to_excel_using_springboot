package com.example.demo;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;

@Service
public class CourseService {

	@Autowired
	private CourseDao courseDao;
	
	@Autowired
	private CourseRepository courseRepository;

	public Course courseSave(Course course) {
		// TODO Auto-generated method stub
		return courseDao.courseSave(course);
	}
	
	public void downloadExcel(HttpServletResponse response) throws Exception {
		
       List<Course> list = courseRepository.findAll();
		
		HSSFWorkbook workbook=new HSSFWorkbook();
		
		HSSFSheet sheet = workbook.createSheet("Course Info");
		
		// this for header
		HSSFRow row = sheet.createRow(0);
		
		row.createCell(0).setCellValue("Id");
		row.createCell(1).setCellValue("name");
		row.createCell(2).setCellValue("price");
		
		// this for another rows
		int dataRowIndex=1;
		for(Course course:list) {
			HSSFRow dataRow = sheet.createRow(dataRowIndex);
			
			dataRow.createCell(0).setCellValue(course.getId());
			dataRow.createCell(1).setCellValue(course.getName());
			dataRow.createCell(2).setCellValue(course.getPrice());
			
			dataRowIndex++;
		}
		ServletOutputStream ops = response.getOutputStream();
		workbook.write(ops);
		workbook.close();
		ops.close();
	}
}
