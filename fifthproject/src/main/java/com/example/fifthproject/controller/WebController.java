package com.example.fifthproject.controller;

import com.example.fifthproject.model.CourseModel;
import com.example.fifthproject.model.StudentModel;
import com.example.fifthproject.model.UserModel;
import com.example.fifthproject.service.AuthService;
import com.example.fifthproject.service.CourseService;
import com.example.fifthproject.service.StudentService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class WebController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private CourseService courseService;

    @Autowired
    private AuthService authService;

    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginPage(Model model, HttpServletRequest request) {
        String error = (String) request.getAttribute("error");
        if (error != null) {
            model.addAttribute("error", "Неверное имя пользователя или пароль");
        }
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new UserModel());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("user") UserModel user, 
                          BindingResult bindingResult, 
                          RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "register";
        }

        try {
            authService.register(user);
            redirectAttributes.addFlashAttribute("success", "Регистрация прошла успешно! Теперь вы можете войти в систему.");
            return "redirect:/login";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/register";
        }
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, 
                       @RequestParam String password, 
                       HttpSession session) {
        try {
            return "redirect:/dashboard";
        } catch (Exception e) {
            return "redirect:/login?error=true";
        }
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }

        String username = authentication.getName();
        UserModel currentUser = authService.getUserByUsername(username);
        model.addAttribute("currentUser", currentUser);

        List<StudentModel> students = studentService.findAllStudent();
        List<CourseModel> courses = courseService.findAllCourses();

        model.addAttribute("students", students);
        model.addAttribute("courses", courses);
        model.addAttribute("studentCount", students.size());
        model.addAttribute("courseCount", courses.size());

        return "dashboard";
    }

    @PostMapping("/students/add")
    public String addStudent(@RequestParam String name, 
                           @RequestParam String email, 
                           RedirectAttributes redirectAttributes) {
        try {
            StudentModel student = new StudentModel();
            student.setName(name);
            student.setEmail(email);
            studentService.createStudent(student);
            redirectAttributes.addFlashAttribute("success", "Студент успешно добавлен!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Ошибка при добавлении студента: " + e.getMessage());
        }
        return "redirect:/dashboard";
    }

    @PostMapping("/courses/add")
    public String addCourse(@RequestParam String name, 
                          @RequestParam String description, 
                          RedirectAttributes redirectAttributes) {
        try {
            CourseModel course = new CourseModel();
            course.setName(name);
            course.setDescription(description);
            courseService.createCourse(course);
            redirectAttributes.addFlashAttribute("success", "Курс успешно добавлен!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Ошибка при добавлении курса: " + e.getMessage());
        }
        return "redirect:/dashboard";
    }

    @GetMapping("/students/edit/{id}")
    public String editStudentForm(@PathVariable Long id, Model model, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }

        try {
            StudentModel student = studentService.findStudentById(id);
            model.addAttribute("student", student);
            return "edit-student";
        } catch (Exception e) {
            return "redirect:/dashboard?error=student_not_found";
        }
    }

    @PostMapping("/students/update")
    public String updateStudent(@RequestParam Long id,
                              @RequestParam String name,
                              @RequestParam String email,
                              RedirectAttributes redirectAttributes) {
        try {
            StudentModel student = studentService.findStudentById(id);
            student.setName(name);
            student.setEmail(email);
            studentService.updateStudent(student);
            redirectAttributes.addFlashAttribute("success", "Студент успешно обновлен!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Ошибка при обновлении студента: " + e.getMessage());
        }
        return "redirect:/dashboard";
    }

    @PostMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            studentService.deleteStudent(id);
            redirectAttributes.addFlashAttribute("success", "Студент успешно удален!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Ошибка при удалении студента: " + e.getMessage());
        }
        return "redirect:/dashboard";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        SecurityContextHolder.clearContext();
        return "redirect:/login?logout=true";
    }
}
