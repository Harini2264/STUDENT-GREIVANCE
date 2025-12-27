package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Department;
import com.examly.springapp.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    public Department addDepartment(Department department) {
        return departmentRepository.save(department);
    }

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id).orElse(null);
    }

    public Department updateDepartment(Long id, Department department) {
        Department existing = departmentRepository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }
        existing.setDepartmentName(department.getDepartmentName());
        existing.setContactEmail(department.getContactEmail());
        existing.setContactPhone(department.getContactPhone());
        return departmentRepository.save(existing);
    }

    public Page<Department> getDepartmentsWithPagination(int pageNo, int pageSize) {
        return departmentRepository.findAll(
                PageRequest.of(pageNo, pageSize, Sort.by("departmentId")));
    }
}
