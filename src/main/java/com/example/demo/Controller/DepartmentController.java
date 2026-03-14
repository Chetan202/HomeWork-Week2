package com.example.demo.Controller;

import com.example.demo.DTO.DepartmentDTO;
import com.example.demo.Service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping(path = "/departments")
public class DepartmentController {
    private final DepartmentService departmentService;
    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }
    @GetMapping(path = "/{departmentId}")
    public ResponseEntity<DepartmentDTO> getDepartmentById(@PathVariable Long departmentId) {
        Optional<DepartmentDTO> departmentDTO = departmentService.getDepartmentById(departmentId);
        return departmentDTO.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
    @GetMapping
    public ResponseEntity<?> getAllDepartments() {
        return ResponseEntity.ok(departmentService.getAllDepartments());
    }
    @PostMapping
    public ResponseEntity<DepartmentDTO> createNewDeparment(@RequestBody @Valid DepartmentDTO inputDeparment){
        DepartmentDTO createdDepartment = departmentService.createNewDeparment(inputDeparment);
        return ResponseEntity.ok(createdDepartment);
    }
    @PutMapping(path = "/{departmentId}")
    public ResponseEntity<DepartmentDTO> updateDepartmentById(@PathVariable Long departmentId, @RequestBody DepartmentDTO departmentDTO) {
        DepartmentDTO updatedDepartment = departmentService.updateDepartmentById(departmentId, departmentDTO);
        return ResponseEntity.ok(updatedDepartment);
    }
    @DeleteMapping(path = "/{departmentId}")
    public ResponseEntity<?> deleteDepartmentById(@PathVariable Long departmentId) {
        boolean isDeleted = departmentService.deleteDepartmentById(departmentId);
        if (isDeleted) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @PatchMapping(path = "/{departmentId}")
    public ResponseEntity<DepartmentDTO> updatePartialDepartmentById(@PathVariable Long departmentId, @RequestBody Map<String,Object> updates) {
        DepartmentDTO updatedDepartment = departmentService.updatePartialDepartmentById(departmentId, updates);
        if(departmentId == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedDepartment);
    }
}
