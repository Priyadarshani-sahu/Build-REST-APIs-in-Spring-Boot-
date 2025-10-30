package com.springApi.LearingRestAPIs.service;

import com.springApi.LearingRestAPIs.dto.AddStudentRequestDto;
import com.springApi.LearingRestAPIs.dto.StudentDto;

import java.util.List;
import java.util.Map;

public interface StudentService
{
    List<StudentDto> getAllStudent();

    StudentDto getStudentById(Long id);

    List<StudentDto> getAllStudents();

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto);

    void deleteStudentById(Long id);

    StudentDto updatePartialStudent(Long id, Map<String, Object> updates);
}
