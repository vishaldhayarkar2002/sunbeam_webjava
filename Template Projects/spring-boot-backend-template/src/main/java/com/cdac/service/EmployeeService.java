package com.cdac.service;

import com.cdac.dto.EmployeeDto;

import java.util.List;

public interface EmployeeService {

    List<EmployeeDto> findAll();

    EmployeeDto save(EmployeeDto entity);

    EmployeeDto findById(Long id);

    void deleteById(Long id);
}
