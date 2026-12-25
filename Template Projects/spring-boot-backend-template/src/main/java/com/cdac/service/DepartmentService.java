package com.cdac.service;

import com.cdac.dto.DepartmentDto;

import java.util.List;

public interface DepartmentService {

    List<DepartmentDto> findAll();

    DepartmentDto save(DepartmentDto entity);

    DepartmentDto findById(Long id);

    void deleteById(Long id);
}
