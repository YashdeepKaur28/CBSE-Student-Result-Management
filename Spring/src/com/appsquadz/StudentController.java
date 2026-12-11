package com.appsquadz;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class StudentController {

    @Autowired
    private StudentDao studentDao;

    
    @RequestMapping(value = "/addForm", method = RequestMethod.GET)
    public String showAddForm() {
        return "AddStudent";
    }

    @RequestMapping(value = "/deleteForm", method = RequestMethod.GET)
    public String showDeleteForm() {
        return "DeleteStudent";
    }

    @RequestMapping(value = "/updateForm", method = RequestMethod.GET)
    public String showUpdateForm() {
        return "UpdateStudent";
    }

    @RequestMapping(value = "/searchForm", method = RequestMethod.GET)
    public String showSearchForm() {
        return "SearchStudent";
    }

    // ---------- ADD 
    @RequestMapping(value = "/add", method = RequestMethod.POST)
    public String addStudent(@RequestParam String id,
                             @RequestParam String name,
                             @RequestParam("class") String cls,
                             @RequestParam String math,
                             @RequestParam String science,
                             @RequestParam String english,
                             @RequestParam String hindi,
                             @RequestParam String sst,
                             Model model) {
        try {
            double m  = Double.parseDouble(math);
            double sc = Double.parseDouble(science);
            double e  = Double.parseDouble(english);
            double h  = Double.parseDouble(hindi);
            double s  = Double.parseDouble(sst);

            if (m < 0 || m > 100 || sc < 0 || sc > 100 ||
                e < 0 || e > 100 || h < 0 || h > 100 ||
                s < 0 || s > 100) {
                model.addAttribute("error", "Error: Marks must be between 0 and 100.");
                return "AddResult";
            }

            Object[] r = GradeUtil.calculateFullResult(m, sc, e, h, s);

            Student student = new Student();
            student.setStudentId(Integer.parseInt(id));
            student.setName(name);
            student.setClassName(cls);
            student.setMathMarks(m);
            student.setScienceMarks(sc);
            student.setEnglishMarks(e);
            student.setHindiMarks(h);
            student.setSstMarks(s);
            student.setTotalMarks((Double) r[0]);
            student.setPercentage((Double) r[1]);
            student.setGrade((String) r[2]);

            studentDao.addStudent(student);
            model.addAttribute("success", true);
            model.addAttribute("message", "Student added successfully!");

        } catch (NumberFormatException nfe) {
            model.addAttribute("error", "Error: Invalid numeric input.");
        } catch (Exception ex) {
            model.addAttribute("error", "Error: " + ex.getMessage());
        }
        return "AddResult";
    }

    // ---------- DELETE 
    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    public String deleteStudent(@RequestParam String id, Model model) {
        try {
            int rows = studentDao.deleteStudent(Integer.parseInt(id));
            model.addAttribute("success", rows > 0);
            model.addAttribute("message",
                    rows > 0 ? "Student deleted successfully!" : "No student found with the given ID.");
        } catch (NumberFormatException nfe) {
            model.addAttribute("error", "Error: Invalid ID.");
        } catch (Exception ex) {
            model.addAttribute("error", "Error: " + ex.getMessage());
        }
        return "DeleteResult";
    }

    // ---------- UPDATE 
    @RequestMapping(value = "/update", method = RequestMethod.POST)
    public String updateStudent(@RequestParam String id,
                                @RequestParam String math,
                                @RequestParam String science,
                                @RequestParam String english,
                                @RequestParam String hindi,
                                @RequestParam String sst,
                                Model model) {
        try {
            double m  = Double.parseDouble(math);
            double sc = Double.parseDouble(science);
            double e  = Double.parseDouble(english);
            double h  = Double.parseDouble(hindi);
            double s  = Double.parseDouble(sst);

            if (m < 0 || m > 100 || sc < 0 || sc > 100 ||
                e < 0 || e > 100 || h < 0 || h > 100 ||
                s < 0 || s > 100) {
                model.addAttribute("error", "Error: Marks must be between 0 and 100.");
                return "UpdateResult";
            }

            Object[] r = GradeUtil.calculateFullResult(m, sc, e, h, s);

            Student student = new Student();
            student.setStudentId(Integer.parseInt(id));
            student.setMathMarks(m);
            student.setScienceMarks(sc);
            student.setEnglishMarks(e);
            student.setHindiMarks(h);
            student.setSstMarks(s);
            student.setTotalMarks((Double) r[0]);
            student.setPercentage((Double) r[1]);
            student.setGrade((String) r[2]);

            int rows = studentDao.updateStudent(student);
            model.addAttribute("success", rows > 0);
            model.addAttribute("id", student.getStudentId());
            if (rows > 0) {
                model.addAttribute("total", student.getTotalMarks());
                model.addAttribute("percentage", student.getPercentage());
                model.addAttribute("grade", student.getGrade());
            }
        } catch (NumberFormatException nfe) {
            model.addAttribute("error", "Error: Invalid numeric input.");
        } catch (Exception ex) {
            model.addAttribute("error", "Error: " + ex.getMessage());
        }
        return "UpdateResult";
    }

    // ---------- SEARCH
    @RequestMapping(value = "/search", method = RequestMethod.GET)
    public String searchStudent(@RequestParam String id, Model model) {
        try {
            int sid = Integer.parseInt(id);
            Student student = studentDao.getStudent(sid);
            if (student != null) {
                model.addAttribute("student", student);
            } else {
                model.addAttribute("notFound", true);
                model.addAttribute("searchedId", sid);
            }
        } catch (NumberFormatException nfe) {
            model.addAttribute("error", "Error: Invalid ID.");
        } catch (Exception ex) {
            model.addAttribute("error", "Error: " + ex.getMessage());
        }
        return "SearchResult";
    }

    // ---------- DISPLAY ALL 
    @RequestMapping(value = "/displayall", method = RequestMethod.GET)
    public String displayAll(Model model) {
        try {
            List<Student> students = studentDao.listStudents();
            model.addAttribute("students", students);
        } catch (Exception ex) {
            model.addAttribute("error", "Error: " + ex.getMessage());
        }
        return "DisplayAll";
    }
}