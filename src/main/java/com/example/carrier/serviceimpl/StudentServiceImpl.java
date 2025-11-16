package com.example.carrier.serviceimpl;

import com.example.carrier.dto.StudentDto;
import com.example.carrier.entity.Student;
import com.example.carrier.mapper.StudentMapper;
import com.example.carrier.repository.StudentRepository;
import com.example.carrier.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // ✅ Create Student
    @Override
    public StudentDto createStudent(StudentDto studentDto) {
        Student student = StudentMapper.mapToEntity(studentDto);
        Student savedStudent = studentRepository.save(student);
        return StudentMapper.mapToDto(savedStudent);
    }

    // ✅ Get All Students
    @Override
    public List<StudentDto> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(StudentMapper::mapToDto)
                .collect(Collectors.toList());
    }

    // ✅ Get Student by ID
    @Override
    public StudentDto getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
        return StudentMapper.mapToDto(student);
    }

    // ✅ Update Student
    @Override
    public StudentDto updateStudent(Long id, StudentDto studentDto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

        student.setName(studentDto.getName());
        student.setEmail(studentDto.getEmail());
        student.setCourse(studentDto.getCourse());

        Student updatedStudent = studentRepository.save(student);
        return StudentMapper.mapToDto(updatedStudent);
    }

    // ✅ Delete Student
    @Override
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}
