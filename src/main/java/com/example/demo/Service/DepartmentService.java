package com.example.demo.Service;

import com.example.demo.DTO.DepartmentDTO;
import com.example.demo.Repository.DepartmentRepository;
import com.example.demo.entity.Department;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.lang.reflect.Field;
import java.util.Map;
import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final ModelMapper modelMapper;

    public DepartmentService(DepartmentRepository departmentRepository, ModelMapper modelMapper) {
        this.departmentRepository = departmentRepository;
        this.modelMapper = modelMapper;
    }

    // Get department by ID
    public Optional<DepartmentDTO> getDepartmentById(Long id) {
        return departmentRepository.findById(id).map(department -> modelMapper.map(department, DepartmentDTO.class));
    }

    // Get all departments
    public List<DepartmentDTO> getAllDepartments() {
        List<Department> departmentsEntity = departmentRepository.findAll();
        return departmentsEntity.stream()
                .map(dept -> modelMapper.map(dept, DepartmentDTO.class))
                .toList();
    }

    //Create a new department
    public DepartmentDTO createNewDeparment(DepartmentDTO inputDeparment) {
        Department tosaveEntity = modelMapper.map(inputDeparment, Department.class);
        Department savedDepartmentEntity = departmentRepository.save(tosaveEntity);
        return modelMapper.map(savedDepartmentEntity, DepartmentDTO.class);
    }

    // Update an existing department
    public DepartmentDTO updateDepartmentById(Long id, DepartmentDTO departmentDTO) {
        isExistByDepartmentId(id);
        Department departmentEntity = modelMapper.map(departmentDTO, Department.class);
        departmentEntity.setId(id);
        Department updatedDepartmentEntity = departmentRepository.save(departmentEntity);
        return modelMapper.map(updatedDepartmentEntity, DepartmentDTO.class);
    }
    // Delete a department by ID
    public boolean deleteDepartmentById(Long id) {
        isExistByDepartmentId(id);
        departmentRepository.deleteById(id);
        return true;
    }
    // Partial update of a department
    public DepartmentDTO updatePartialDepartmentById(Long id, Map<String,Object> updates){
    isExistByDepartmentId(id);
    Department departmentEntity = departmentRepository.findById(id).get();
        updates.forEach((field, value) -> {
            try {
                Field fieldTobeUpdated = Department.class.getDeclaredField(field);
                fieldTobeUpdated.setAccessible(true);
                fieldTobeUpdated.set(departmentEntity, value);
            } catch (NoSuchFieldException | IllegalAccessException e) {
                throw new RuntimeException("Invalid field: " + field);
            }
        });
    return modelMapper.map(departmentRepository.save(departmentEntity),DepartmentDTO.class);
    }

    public void isExistByDepartmentId(Long id) {
        boolean exists = departmentRepository.existsById(id);
        if (!exists) {
            throw new RuntimeException("Department with id " + id + " not found");
        }
    }
}