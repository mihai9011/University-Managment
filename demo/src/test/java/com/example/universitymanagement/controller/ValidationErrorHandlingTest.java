package com.example.universitymanagement.controller;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import com.example.universitymanagement.model.BaseEntity;
import com.example.universitymanagement.model.Course;
import com.example.universitymanagement.model.Department;
import com.example.universitymanagement.model.Enrollment;
import com.example.universitymanagement.model.Room;
import com.example.universitymanagement.model.Staff;
import com.example.universitymanagement.model.Student;
import com.example.universitymanagement.model.TeachingAssignment;
import com.example.universitymanagement.model.University;
import com.example.universitymanagement.repository.SeedReader;
import com.example.universitymanagement.service.DepartmentService;
import com.example.universitymanagement.service.RoomService;
import com.example.universitymanagement.service.StudentService;
import com.example.universitymanagement.service.UniversityService;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;

@SpringBootTest
class ValidationErrorHandlingTest {

    @Autowired private WebApplicationContext context;
    @Autowired private Validator validator;
    @Autowired private UniversityService universities;
    @Autowired private DepartmentService departments;
    @Autowired private RoomService rooms;
    @Autowired private StudentService students;

    private MockMvc mockMvc;

    @BeforeEach
    void setupMockMvc() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    @Test
    void seedDataPassesBeanValidationAndHasAtLeastTenRecords() {
        assertSeedValid("university.json", University.class);
        assertSeedValid("department.json", Department.class);
        assertSeedValid("room.json", Room.class);
        assertSeedValid("course.json", Course.class);
        assertSeedValid("staff.json", Staff.class);
        assertSeedValid("student.json", Student.class);
        assertSeedValid("enrollment.json", Enrollment.class);
        assertSeedValid("teachingassignment.json", TeachingAssignment.class);
    }

    private <T extends BaseEntity> void assertSeedValid(String file, Class<T> type) {
        List<T> records = SeedReader.read(file, type);
        assertTrue(records.size() >= 10, file + " must have at least 10 records");
        for (T record : records) {
            Set<ConstraintViolation<T>> violations = validator.validate(record);
            assertTrue(violations.isEmpty(), file + " record " + record.getId() + " failed validation: " + violations);
        }
    }

    @Test
    void fieldValidationErrorsReturnFormWithMessagesInAllEightControllers() throws Exception {
        mockMvc.perform(post("/universities").param("name", "").param("city", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("university/form"))
                .andExpect(model().attributeHasFieldErrors("university", "name", "city"))
                .andExpect(content().string(containsString("University name is required")));

        mockMvc.perform(post("/departments").param("name", "").param("universityId", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("department/form"))
                .andExpect(model().attributeHasFieldErrors("department", "name", "universityId"))
                .andExpect(content().string(containsString("Department name is required")));

        mockMvc.perform(post("/rooms").param("number", "").param("capacity", "0").param("universityId", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("room/form"))
                .andExpect(model().attributeHasFieldErrors("room", "number", "capacity", "universityId"))
                .andExpect(content().string(containsString("Capacity must be greater than 0")));

        mockMvc.perform(post("/courses").param("title", "").param("credits", "0").param("semester", "")
                        .param("departmentId", "").param("roomId", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("course/form"))
                .andExpect(model().attributeHasFieldErrors("course", "title", "credits", "semester", "departmentId", "roomId"))
                .andExpect(content().string(containsString("Credits must be greater than 0")));

        mockMvc.perform(post("/students").param("name", "").param("email", "not-an-email")
                        .param("birthDate", LocalDate.now().plusDays(5).toString()))
                .andExpect(status().isOk())
                .andExpect(view().name("student/form"))
                .andExpect(model().attributeHasFieldErrors("student", "name", "email", "birthDate"))
                .andExpect(content().string(containsString("Birth date must be in the past")));

        mockMvc.perform(post("/staff").param("type", "teacher").param("name", "")
                        .param("title", "").param("departmentId", "").param("email", "bad")
                        .param("hireDate", LocalDate.now().plusDays(5).toString()))
                .andExpect(status().isOk())
                .andExpect(view().name("staff/form"))
                .andExpect(model().attributeHasFieldErrors("staffDto", "name", "title", "departmentId", "email", "hireDate"))
                .andExpect(content().string(containsString("Title is required")))
                .andExpect(content().string(containsString("Title must be between 2 and 50 characters")));

        mockMvc.perform(post("/enrollments").param("studentId", "").param("courseId", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("enrollment/form"))
                .andExpect(model().attributeHasFieldErrors("enrollment", "studentId", "courseId"))
                .andExpect(content().string(containsString("Student ID is required")));

        mockMvc.perform(post("/teachingassignments").param("courseId", "").param("staffId", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("teachingassignment/form"))
                .andExpect(model().attributeHasFieldErrors("teachingAssignment", "courseId", "staffId"))
                .andExpect(content().string(containsString("Course ID is required")));
    }

    @Test
    void validAssistantSaveSucceedsEvenWhenTeacherFieldsAreEmpty() throws Exception {
        mockMvc.perform(post("/staff").param("type", "assistant").param("name", "Assistant Test")
                        .param("role", "TA"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/staff"));
    }

    @Test
    void businessErrorsGoBackToFormViaReject() throws Exception {
        mockMvc.perform(post("/departments").param("name", "CS").param("universityId", "missing-uni"))
                .andExpect(status().isOk())
                .andExpect(view().name("department/form"))
                .andExpect(model().attributeHasErrors("department"))
                .andExpect(content().string(containsString("University with id missing-uni not found")));

        mockMvc.perform(post("/rooms").param("number", "A1").param("capacity", "30").param("universityId", "missing-uni"))
                .andExpect(status().isOk())
                .andExpect(view().name("room/form"))
                .andExpect(model().attributeHasErrors("room"))
                .andExpect(content().string(containsString("University with id missing-uni not found")));

        mockMvc.perform(post("/courses").param("title", "Algo").param("credits", "5").param("semester", "1")
                        .param("departmentId", "missing-dep").param("roomId", "missing-room"))
                .andExpect(status().isOk())
                .andExpect(view().name("course/form"))
                .andExpect(model().attributeHasErrors("course"))
                .andExpect(content().string(containsString("Department with id missing-dep not found")));

        String email = UUID.randomUUID() + "@test.com";
        students.save(new Student("Existing Student", email, LocalDate.of(2000, 1, 1)));
        mockMvc.perform(post("/students").param("name", "Duplicate").param("email", email)
                        .param("birthDate", "2001-01-01"))
                .andExpect(status().isOk())
                .andExpect(view().name("student/form"))
                .andExpect(model().attributeHasErrors("student"))
                .andExpect(content().string(containsString("Student e-mail already in use!")));

        mockMvc.perform(post("/staff").param("type", "teacher").param("name", "Prof Test")
                        .param("title", "Prof").param("departmentId", "missing-dep")
                        .param("email", UUID.randomUUID() + "@test.com").param("hireDate", "2020-01-01"))
                .andExpect(status().isOk())
                .andExpect(view().name("staff/form"))
                .andExpect(model().attributeHasErrors("staffDto"))
                .andExpect(content().string(containsString("Department with id missing-dep doesn")));

        mockMvc.perform(post("/enrollments").param("studentId", "missing-stu").param("courseId", "missing-course")
                        .param("grade", "NA"))
                .andExpect(status().isOk())
                .andExpect(view().name("enrollment/form"))
                .andExpect(model().attributeHasErrors("enrollment"))
                .andExpect(content().string(containsString("Student Id from enrollment doesn")));

        mockMvc.perform(post("/teachingassignments").param("courseId", "missing-course")
                        .param("staffId", "missing-staff").param("managing", "COURSE"))
                .andExpect(status().isOk())
                .andExpect(view().name("teachingassignment/form"))
                .andExpect(model().attributeHasErrors("teachingAssignment"))
                .andExpect(content().string(containsString("Course Id does not exist!")));
    }

    @Test
    void deleteRejectionAndControllerAdviceAvoidWhitelabelPage() throws Exception {
        University uni = universities.save(new University("Test Uni", "Cluj"));
        departments.save(new Department("Test Dep", uni.getId()));
        rooms.save(new Room(20, "101", uni.getId()));

        mockMvc.perform(post("/universities/" + uni.getId() + "/delete"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/universities"))
                .andExpect(flash().attributeExists("error"));

        mockMvc.perform(get("/students/does-not-exist"))
                .andExpect(status().isBadRequest())
                .andExpect(view().name("error"))
                .andExpect(content().string(containsString("Student with id does-not-exist not found")))
                .andExpect(content().string(not(containsString("Whitelabel Error Page"))));

        mockMvc.perform(get("/students/1/delete"))
                .andExpect(status().isMethodNotAllowed())
                .andExpect(view().name("error"))
                .andExpect(content().string(not(containsString("Whitelabel Error Page"))));

        mockMvc.perform(get("/nonexistent-page"))
                .andExpect(status().isNotFound())
                .andExpect(view().name("error"))
                .andExpect(content().string(not(containsString("Whitelabel Error Page"))));
    }
}
