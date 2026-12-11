package com.appsquadz;

import java.io.PrintWriter;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ExcelController {

    @Autowired
    private StudentDao studentDao;

    @RequestMapping("/excel")
    public void download(@RequestParam(value = "id", required = false) String id,
                         HttpServletResponse res) throws Exception {
        boolean isSingle = (id != null && !id.trim().isEmpty());

        try {
            if (isSingle) {
                int sid = Integer.parseInt(id);
                res.setHeader("Content-Disposition",
                        "attachment; filename=student_" + sid + ".xls");
            } else {
                res.setHeader("Content-Disposition",
                        "attachment; filename=all_students.xls");
            }
            res.setContentType("application/vnd.ms-excel");
            PrintWriter out = res.getWriter();

            out.println("ID\tName\tClass\tMaths\tScience\tEnglish\tHindi\tSST\tTotal\tPercentage\tGrade");

            if (isSingle) {
                Student s = studentDao.getStudent(Integer.parseInt(id));
                if (s != null) {
                    writeRow(out, s);
                } else {
                    out.println("\nNo student found with ID: " + id);
                }
            } else {
                List<Student> students = studentDao.listStudents();
                for (Student s : students) {
                    writeRow(out, s);
                }
            }
        } catch (Exception e) {
            res.setContentType("text/html");
            PrintWriter out = res.getWriter();
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }

    private void writeRow(PrintWriter out, Student s) {
        out.print(s.getStudentId()      + "\t");
        out.print(s.getName()           + "\t");
        out.print(s.getClassName()      + "\t");
        out.print(s.getMathMarks()      + "\t");
        out.print(s.getScienceMarks()   + "\t");
        out.print(s.getEnglishMarks()   + "\t");
        out.print(s.getHindiMarks()     + "\t");
        out.print(s.getSstMarks()       + "\t");
        out.print(s.getTotalMarks()     + "\t");
        out.print(s.getPercentage()     + "\t");
        out.println(s.getGrade());
    }
}