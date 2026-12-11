package com.appsquadz;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class StudentMapper implements RowMapper<Student> {

    public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
        Student s = new Student();
        s.setStudentId(rs.getInt("student_id"));
        s.setName(rs.getString("name"));
        s.setClassName(rs.getString("class"));
        s.setMathMarks(rs.getDouble("math_marks"));
        s.setScienceMarks(rs.getDouble("science_marks"));
        s.setEnglishMarks(rs.getDouble("english_marks"));
        s.setHindiMarks(rs.getDouble("hindi_marks"));
        s.setSstMarks(rs.getDouble("sst_marks"));
        s.setTotalMarks(rs.getDouble("total_marks"));
        s.setPercentage(rs.getDouble("percentage"));
        s.setGrade(rs.getString("grade"));
        return s;
    }
}