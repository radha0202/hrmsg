package com.example.hr_msg.dto;

import lombok.*;


import java.time.LocalDate;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentDTO {
private Long id;


private String firstName;


private String lastName;


private String email;


private String course;


private LocalDate dob;
}