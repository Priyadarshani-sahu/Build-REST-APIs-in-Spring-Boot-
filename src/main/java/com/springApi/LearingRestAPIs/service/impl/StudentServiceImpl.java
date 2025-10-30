package com.springApi.LearingRestAPIs.service.impl;

import com.springApi.LearingRestAPIs.dto.AddStudentRequestDto;
import com.springApi.LearingRestAPIs.dto.StudentDto;
import com.springApi.LearingRestAPIs.entity.Student;
import com.springApi.LearingRestAPIs.repository.StudentRepository;
import com.springApi.LearingRestAPIs.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper = new ModelMapper();

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students.stream()
                .map(student -> new StudentDto(student.getId(), student.getName(), student.getEmail()))
                .toList();
    }

    @Override
    public List<StudentDto> getAllStudent() {
        return List.of();
    }

    @Override
    public StudentDto getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with Id: " + id));
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
        Student student = new Student();
        student.setName(addStudentRequestDto.getName());
        student.setEmail(addStudentRequestDto.getEmail());
        Student savedStudent = studentRepository.save(student);
        return new StudentDto(savedStudent.getId(), savedStudent.getName(), savedStudent.getEmail());
    }

    @Override
    public StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with Id: " + id));

        student.setName(addStudentRequestDto.getName());
        student.setEmail(addStudentRequestDto.getEmail());

        Student updatedStudent = studentRepository.save(student);
        return new StudentDto(updatedStudent.getId(), updatedStudent.getName(), updatedStudent.getEmail());
    }

    @Override
    public void deleteStudentById(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new IllegalArgumentException("Student does not exist by Id: " + id);
        }
        studentRepository.deleteById(id);
    }


    @Override
    public StudentDto updatePartialStudent(Long id, Map<String, Object> updates) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with Id: " + id));

        updates.forEach((field, value) -> {
            switch (field) {
                case "name":
                    student.setName((String) value);
                    break;
                case "email":
                    student.setEmail((String) value);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown field: " + field);
            }
        });

        Student updatedStudent = studentRepository.save(student);
        return new StudentDto(updatedStudent.getId(), updatedStudent.getName(), updatedStudent.getEmail());
    }
}
