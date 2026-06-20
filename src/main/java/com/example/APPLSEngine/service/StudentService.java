package com.example.APPLSEngine.service;

import com.example.APPLSEngine.dto.StudentRequest;
import com.example.APPLSEngine.dto.StudentResponse;
import java.util.List;

public interface StudentService {

    StudentResponse create(StudentRequest request);

    List<StudentResponse> findAll();

    StudentResponse findById(Long id);

    StudentResponse update(Long id, StudentRequest request);

    void delete(Long id);
}
