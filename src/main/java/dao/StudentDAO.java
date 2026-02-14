package dao;

import model.Student;

import java.util.List;

public interface StudentDAO {

    public void addStudent(Student s);
    List<Student> getAllStudents();

    Student getStudentById(int id);

    void updateStudent(Student s);

    void deleteStudent(int id);

}
