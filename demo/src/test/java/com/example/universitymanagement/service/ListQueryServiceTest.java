package com.example.universitymanagement.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.universitymanagement.model.Assistant;
import com.example.universitymanagement.model.AssistantRole;
import com.example.universitymanagement.model.Course;
import com.example.universitymanagement.model.Department;
import com.example.universitymanagement.model.Enrollment;
import com.example.universitymanagement.model.ManagingType;
import com.example.universitymanagement.model.Staff;
import com.example.universitymanagement.model.Student;
import com.example.universitymanagement.model.Teacher;
import com.example.universitymanagement.model.TeachingAssignment;
import com.example.universitymanagement.model.University;
import com.example.universitymanagement.repository.Repo;

@ExtendWith(MockitoExtension.class)
class ListQueryServiceTest {

    @Mock private Repo<Course> courseRepo;
    @Mock private Repo<Department> departmentRepo;
    @Mock private Repo<Enrollment> enrollmentRepo;
    @Mock private Repo<Staff> staffRepo;
    @Mock private Repo<Student> studentRepo;
    @Mock private Repo<TeachingAssignment> assignmentRepo;
    @Mock private Repo<University> universityRepo;

    private CourseService courses;
    private DepartmentService departments;
    private EnrollmentService enrollments;
    private StaffService staff;
    private StudentService students;
    private TeachingAssignmentService assignments;
    private UniversityService universities;

    @BeforeEach
    void setUp() {
        courses = new CourseService(courseRepo, null, null, null, null);
        departments = new DepartmentService(departmentRepo, null);
        enrollments = new EnrollmentService(enrollmentRepo, null, null);
        staff = new StaffService(staffRepo, null, null, null);
        students = new StudentService(studentRepo, null);
        assignments = new TeachingAssignmentService(null, assignmentRepo, null);
        universities = new UniversityService(universityRepo);
    }

    @Test
    void filtersAndSortsCourses() {
        List<Course> data = List.of(
                new Course("Algorithms", 7, "Fall", "D1", "R1"),
                new Course("Biology", 3, "Spring", "D2", "R2"),
                new Course("Calculus", 5, "Fall", "D1", "R3"));
        when(courseRepo.findAll()).thenReturn(data);

        assertEquals(List.of("Algorithms", "Calculus"), courses.getAll("a", "fall", "credits", "desc").stream()
                .map(Course::getTitle).toList());
        assertEquals(List.of("Algorithms", "Biology", "Calculus"), courses.getAll("", "", "title", "asc").stream()
                .map(Course::getTitle).toList());
        assertEquals(List.of("Algorithms", "Calculus", "Biology"), courses.getAll("", "", "credits", "desc").stream()
                .map(Course::getTitle).toList());
    }

    @Test
    void filtersAndSortsDepartments() {
        List<Department> data = List.of(
                new Department("Physics", "U1"),
                new Department("Chemistry", "U2"),
                new Department("Mathematics", "U1"));
        when(departmentRepo.findAll()).thenReturn(data);

        assertEquals(List.of("Mathematics"), departments.getAll("ma", "u1", "name", "asc").stream()
                .map(Department::getName).toList());
        assertEquals(List.of("Chemistry", "Mathematics", "Physics"), departments.getAll("", "", "name", "asc").stream()
                .map(Department::getName).toList());
        assertEquals(List.of("Chemistry", "Physics", "Mathematics"), departments.getAll("", "", "universityId", "desc").stream()
                .map(Department::getName).toList());
    }

    @Test
    void filtersAndSortsEnrollments() {
        List<Enrollment> data = List.of(
                new Enrollment("S2", "C1"),
                new Enrollment("S1", "C2"),
                new Enrollment("S1", "C1"));
        when(enrollmentRepo.findAll()).thenReturn(data);

        assertEquals(List.of("S1-C2"), enrollments.getAll("s1", "c2", "studentId", "asc").stream()
                .map(enrollment -> enrollment.getStudentId() + "-" + enrollment.getCourseId()).toList());
        assertEquals(List.of("S1", "S1", "S2"), enrollments.getAll("", "", "studentId", "asc").stream()
                .map(Enrollment::getStudentId).toList());
        assertEquals(List.of("C2", "C1", "C1"), enrollments.getAll("", "", "courseId", "desc").stream()
                .map(Enrollment::getCourseId).toList());
    }

    @Test
    void filtersAndSortsStaffByNameAndType() {
        List<Staff> data = List.of(
                new Teacher("Zoe", "Prof", "D1", "zoe@example.test", LocalDate.of(2020, 1, 1)),
                new Assistant("Alex", AssistantRole.TA),
                new Teacher("Mia", "Prof", "D1", "mia@example.test", LocalDate.of(2021, 1, 1)));
        when(staffRepo.findAll()).thenReturn(data);

        assertEquals(List.of("Mia"), staff.getAll("mi", "teacher", "name", "asc").stream()
                .map(Staff::getName).toList());
        assertEquals(List.of("Alex", "Mia", "Zoe"), staff.getAll("", "", "name", "asc").stream()
                .map(Staff::getName).toList());
        assertEquals(List.of("Zoe", "Mia", "Alex"), staff.getAll("", "", "type", "desc").stream()
                .map(Staff::getName).toList());
    }

    @Test
    void filtersAndSortsStudents() {
        List<Student> data = List.of(
                new Student("Cara", "c@example.test", LocalDate.of(2002, 1, 1)),
                new Student("Alice", "a@example.test", LocalDate.of(2000, 1, 1)),
                new Student("Becky", "b@example.test", LocalDate.of(2001, 1, 1)));
        when(studentRepo.findAll()).thenReturn(data);

        assertEquals(List.of("Alice"), students.getAll("ali", "a@", "name", "asc").stream()
                .map(Student::getName).toList());
        assertEquals(List.of("Alice", "Becky", "Cara"), students.getAll("", "", "name", "asc").stream()
                .map(Student::getName).toList());
        assertEquals(List.of("Cara", "Becky", "Alice"), students.getAll("", "", "email", "desc").stream()
                .map(Student::getName).toList());
    }

    @Test
    void filtersAndSortsTeachingAssignments() {
        List<TeachingAssignment> data = List.of(
                new TeachingAssignment("C2", "S3", ManagingType.LAB),
                new TeachingAssignment("C1", "S2", ManagingType.COURSE),
                new TeachingAssignment("C1", "S1", ManagingType.SEMINAR));
        when(assignmentRepo.findAll()).thenReturn(data);

        assertEquals(List.of("C1-S2"), assignments.getAll("c1", "s2", "courseId", "asc").stream()
                .map(assignment -> assignment.getCourseId() + "-" + assignment.getStaffId()).toList());
        assertEquals(List.of("C1", "C1", "C2"), assignments.getAll("", "", "courseId", "asc").stream()
                .map(TeachingAssignment::getCourseId).toList());
        assertEquals(List.of("S3", "S2", "S1"), assignments.getAll("", "", "staffId", "desc").stream()
                .map(TeachingAssignment::getStaffId).toList());
    }

    @Test
    void filtersAndSortsUniversities() {
        List<University> data = List.of(
                new University("North University", "York"),
                new University("Central University", "Cluj"),
                new University("South University", "York"));
        when(universityRepo.findAll()).thenReturn(data);

        assertEquals(List.of("South University"), universities.getAll("south", "york", "name", "asc").stream()
                .map(University::getName).toList());
        assertEquals(List.of("Central University", "North University", "South University"), universities.getAll("", "", "name", "asc").stream()
                .map(University::getName).toList());
        assertEquals(List.of("York", "York", "Cluj"), universities.getAll("", "", "city", "desc").stream()
                .map(University::getCity).toList());
    }
}