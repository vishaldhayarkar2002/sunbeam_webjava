package com.cdac.service.impl;

import com.cdac.service.EmployeeService;
import com.cdac.entity.Employee;
import com.cdac.repository.EmployeeRepository;
import com.cdac.dto.EmployeeDto;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.beans.BeanUtils;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public List<EmployeeDto> findAll() {
        return employeeRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public EmployeeDto save(EmployeeDto dto) {
        Employee entity = mapToEntity(dto);
        Employee saved = employeeRepository.save(entity);
        return mapToDto(saved);
    }

    public EmployeeDto findById(Long id) {
        Employee entity = employeeRepository.findById(id).orElse(null);
        return entity != null ? mapToDto(entity) : null;
    }

    public void deleteById(Long id) {
        employeeRepository.deleteById(id);
    }

    private EmployeeDto mapToDto(Employee entity) {
        if (entity == null) {
            return null;
        }
        EmployeeDto dto = new EmployeeDto();
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    private Employee mapToEntity(EmployeeDto dto) {
        if (dto == null) {
            return null;
        }
        Employee entity = new Employee();
        BeanUtils.copyProperties(dto, entity);
        return entity;
    }
}
