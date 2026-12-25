package com.cdac.service.impl;

import com.cdac.service.DepartmentService;
import com.cdac.entity.Department;
import com.cdac.repository.DepartmentRepository;
import com.cdac.dto.DepartmentDto;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.beans.BeanUtils;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    public List<DepartmentDto> findAll() {
        return departmentRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public DepartmentDto save(DepartmentDto dto) {
        Department entity = mapToEntity(dto);
        Department saved = departmentRepository.save(entity);
        return mapToDto(saved);
    }

    public DepartmentDto findById(Long id) {
        Department entity = departmentRepository.findById(id).orElse(null);
        return entity != null ? mapToDto(entity) : null;
    }

    public void deleteById(Long id) {
        departmentRepository.deleteById(id);
    }

    private DepartmentDto mapToDto(Department entity) {
        if (entity == null) {
            return null;
        }
        DepartmentDto dto = new DepartmentDto();
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    private Department mapToEntity(DepartmentDto dto) {
        if (dto == null) {
            return null;
        }
        Department entity = new Department();
        BeanUtils.copyProperties(dto, entity);
        return entity;
    }
}
