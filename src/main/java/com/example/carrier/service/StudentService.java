package com.example.carrier.service;

import com.example.carrier.dto.StudentDto;
import java.util.List;

public interface StudentService {

    // ✅ Create Student
    StudentDto createStudent(StudentDto studentDto);

    // ✅ Get All Students
    List<StudentDto> getAllStudents();

    // ✅ Get Student by ID
    StudentDto getStudentById(Long id);

    // ✅ Update Student
    StudentDto updateStudent(Long id, StudentDto studentDto);

    // ✅ Delete Student
    void deleteStudent(Long id);
}
