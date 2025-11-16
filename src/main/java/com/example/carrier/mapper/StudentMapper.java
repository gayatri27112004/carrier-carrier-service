package com.example.carrier.mapper;

import com.example.carrier.dto.StudentDto;
import com.example.carrier.entity.Student;

public class StudentMapper {

    // ✅ Convert Entity → DTO
    public static StudentDto mapToDto(Student student) {
        if (student == null) return null;

        StudentDto dto = new StudentDto();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setCourse(student.getCourse());
        return dto;
    }

    // ✅ Convert DTO → Entity
    public static Student mapToEntity(StudentDto dto) {
        if (dto == null) return null;

        Student student = new Student();
        student.setId(dto.getId());
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setCourse(dto.getCourse());
        return student;
    }
}
