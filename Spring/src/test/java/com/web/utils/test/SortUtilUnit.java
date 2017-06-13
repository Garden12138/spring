package com.web.utils.test;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import com.web.pojo.GradeDto;
import com.web.utils.SortUtil;
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(value = { "classpath:SpringMVC.xml", "classpath:/SpringDataSource.xml" })
public class SortUtilUnit {

	@Test
	public void test() {
		System.out.println("Testing...");
	}
	
	@Test
	public void sortStudentByStudentNumberTest(){
		List<GradeDto> grades = new ArrayList<GradeDto>();
		grades.add(new GradeDto("201510098192","曾佳达","100"));
		grades.add(new GradeDto("201510098234","李四","100"));
		grades.add(new GradeDto("201610089666","小泽玛利亚","100"));
		grades.add(new GradeDto("201610089211","麻生希","100"));
		grades.add(new GradeDto("201610089002","周泰","100"));
		List<GradeDto> res1 = SortUtil.sortStudentByStudentNumber(grades);
		if(null != res1){
			for(GradeDto grade : res1){
				System.out.println(grade.toString());
			}
		}
	}
	
	@Test
	public void sortStudentByStudentNameTest(){
		List<GradeDto> grades = new ArrayList<GradeDto>();
		grades.add(new GradeDto("201510098192","曾佳达","100"));
		grades.add(new GradeDto("201510098234","李四","100"));
		grades.add(new GradeDto("201610089666","小泽玛利亚","100"));
		grades.add(new GradeDto("201610089211","麻生希","100"));
		grades.add(new GradeDto("201610089002","周泰","100"));
		List<GradeDto> res2 = SortUtil.sortStudentByStudentName(grades);
		if(null != res2){
			for(GradeDto grade : res2){
				System.out.println(grade.toString());
			}
		}
	}
}
