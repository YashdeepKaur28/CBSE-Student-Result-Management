package com.appsquadz;

import java.util.List;

import javax.sql.DataSource;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;

public class StudentDaoJdbc implements StudentDao {

    private DataSource dataSource;
    private JdbcTemplate jdbcTemplate;

    public void setDataSource(DataSource dataSource) {
        this.dataSource = dataSource;
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    public void addStudent(Student s) {
        String sql = "INSERT INTO cbse_result (student_id, name, class, math_marks, science_marks, "
                   + "english_marks, hindi_marks, sst_marks, total_marks, percentage, grade) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                s.getStudentId(), s.getName(), s.getClassName(),
                s.getMathMarks(), s.getScienceMarks(), s.getEnglishMarks(),
                s.getHindiMarks(), s.getSstMarks(),
                s.getTotalMarks(), s.getPercentage(), s.getGrade());
    }

    public int deleteStudent(int id) {
        String sql = "DELETE FROM cbse_result WHERE student_id = ?";
        return jdbcTemplate.update(sql, id);
    }

    public int updateStudent(Student s) {
        String sql = "UPDATE cbse_result SET math_marks=?, science_marks=?, english_marks=?, "
                   + "hindi_marks=?, sst_marks=?, total_marks=?, percentage=?, grade=? "
                   + "WHERE student_id=?";
        return jdbcTemplate.update(sql,
                s.getMathMarks(), s.getScienceMarks(), s.getEnglishMarks(),
                s.getHindiMarks(), s.getSstMarks(),
                s.getTotalMarks(), s.getPercentage(), s.getGrade(),
                s.getStudentId());
    }

    public Student getStudent(int id) {
        String sql = "SELECT * FROM cbse_result WHERE student_id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, new Object[]{id}, new StudentMapper());
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public List<Student> listStudents() {
        String sql = "SELECT * FROM cbse_result ORDER BY student_id";
        return jdbcTemplate.query(sql, new StudentMapper());
    }
}