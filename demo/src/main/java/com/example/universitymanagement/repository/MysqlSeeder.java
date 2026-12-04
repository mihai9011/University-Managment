package com.example.universitymanagement.repository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import com.example.universitymanagement.model.BaseEntity;
import com.example.universitymanagement.model.Course;
import com.example.universitymanagement.model.Department;
import com.example.universitymanagement.model.Enrollment;
import com.example.universitymanagement.model.Room;
import com.example.universitymanagement.model.Staff;
import com.example.universitymanagement.model.Student;
import com.example.universitymanagement.model.TeachingAssignment;
import com.example.universitymanagement.model.University;

// fills an empty database with the seed json once, later starts keep whatever is stored
@Component
@Profile("mysql")
public class MysqlSeeder implements CommandLineRunner {

    private final Repo<University> universityRepo;
    private final Repo<Department> departmentRepo;
    private final Repo<Room> roomRepo;
    private final Repo<Course> courseRepo;
    private final Repo<Staff> staffRepo;
    private final Repo<Student> studentRepo;
    private final Repo<Enrollment> enrollmentRepo;
    private final Repo<TeachingAssignment> assignmentRepo;

    MysqlSeeder(Repo<University> universityRepo, Repo<Department> departmentRepo, Repo<Room> roomRepo,
                Repo<Course> courseRepo, Repo<Staff> staffRepo, Repo<Student> studentRepo,
                Repo<Enrollment> enrollmentRepo, Repo<TeachingAssignment> assignmentRepo) {
        this.universityRepo = universityRepo;
        this.departmentRepo = departmentRepo;
        this.roomRepo = roomRepo;
        this.courseRepo = courseRepo;
        this.staffRepo = staffRepo;
        this.studentRepo = studentRepo;
        this.enrollmentRepo = enrollmentRepo;
        this.assignmentRepo = assignmentRepo;
    }

    @Override
    public void run(String... args) {
        if (!universityRepo.findAll().isEmpty()) {
            return;
        }

        // parents before children, otherwise the foreign keys reject the insert
        seed("university.json", University.class, universityRepo);
        seed("department.json", Department.class, departmentRepo);
        seed("room.json", Room.class, roomRepo);
        seed("course.json", Course.class, courseRepo);
        seed("staff.json", Staff.class, staffRepo);
        seed("student.json", Student.class, studentRepo);
        seed("enrollment.json", Enrollment.class, enrollmentRepo);
        seed("teachingassignment.json", TeachingAssignment.class, assignmentRepo);

        System.out.println("MySQL seeded with initial data.");
    }

    private <T extends BaseEntity> void seed(String file, Class<T> type, Repo<T> repo) {
        for (T entity : SeedReader.read(file, type)) {
            repo.save(entity);
        }
    }
}
