package com.example.demo.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter

public class DepartmentDTO {

private Long id;
@NotBlank(message = "Department name is required")
    private String title;
@JsonProperty("isActive")
@AssertTrue(message = "Department must be active")
private Boolean isActive;
@PastOrPresent(message = "Age must be in the past or present")
private Integer age;
private LocalDateTime createdAt;


}
