package com.example.demo.DTO;

import com.example.demo.exceptions.ValidPassword;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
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
@Size(max = 100, message = "Department name must be less than 100 characters")
    private String title;
@Email(message = "Email should be valid")
private String email;
@JsonProperty("isActive")
//@AssertTrue(message = "Department must be active")
private Boolean isActive;

@Positive
private Integer age;
//contain one uppercase letter, one lowercase letter, one digit, and one special character
@ValidPassword
private String password;
private LocalDateTime createdAt;


}
