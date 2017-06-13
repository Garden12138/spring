package com.web.utils;

import java.text.CollationKey;
import java.text.Collator;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import com.web.pojo.GradeDto;

/**
 * 排序工具类
 * @author Garden
 * 2017年6月13日
 */
public class SortUtil {
	public static List<GradeDto> sortStudentByStudentNumber(List<GradeDto> grades){
		Comparator<GradeDto> comparator = new Comparator<GradeDto>(){

			@Override
			public int compare(GradeDto grade1, GradeDto grade2) {
				// TODO Auto-generated method stub
				Long result = Long.parseLong(grade1.getXh()) - Long.parseLong(grade2.getXh());
				if(result < 0.0){
					return result.intValue();
				}
				return 0;
			}
			
		};
		Collections.sort(grades,comparator);
		return grades;
	}
	
	public static List<GradeDto> sortStudentByStudentName(List<GradeDto> grades){
		
		Comparator<GradeDto> comparator = new Comparator<GradeDto>(){

			@Override
			public int compare(GradeDto grade1, GradeDto grade2) {
				// TODO Auto-generated method stub
				Collator collator = Collator.getInstance();
				CollationKey key1 = collator.getCollationKey(grade1.getXm());
				CollationKey key2 = collator.getCollationKey(grade2.getXm());
				return key1.compareTo(key2);
			}
			
		};
		Collections.sort(grades,comparator);
		return grades;
	}
}
