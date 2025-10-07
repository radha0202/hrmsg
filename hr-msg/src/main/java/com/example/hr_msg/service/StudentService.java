package com.example.hr_msg.service;

import com.example.hr_msg.dto.*;
Student saved = repository.save(student);
return StudentMapper.toDto(saved);
}


@Override
public StudentDTO updateStudent(Long id, StudentDTO studentDTO) {
Optional<Student> opt = repository.findById(id);
if (opt.isEmpty()) throw new RuntimeException("Student not found with id: " + id);
Student existing = opt.get();
existing.setFirstName(studentDTO.getFirstName());
existing.setLastName(studentDTO.getLastName());
existing.setEmail(studentDTO.getEmail());
existing.setCourse(studentDTO.getCourse());
existing.setDob(studentDTO.getDob());
Student saved = repository.save(existing);
return StudentMapper.toDto(saved);
}


@Override
public StudentDTO getStudentById(Long id) {
return repository.findById(id).map(StudentMapper::toDto).orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
}


@Override
public void deleteStudent(Long id) {
if (!repository.existsById(id)) throw new RuntimeException("Student not found with id: " + id);
repository.deleteById(id);
}


@Override
public Page<StudentDTO> listStudents(Pageable pageable) {
Page<Student> page = repository.findAll(pageable);
List<StudentDTO> dtos = page.stream().map(StudentMapper::toDto).collect(Collectors.toList());
return new PageImpl<>(dtos, pageable, page.getTotalElements());
}


@Override
public Page<StudentDTO> searchByName(String name, Pageable pageable) {
Page<Student> page = repository.findByFirstNameContainsIgnoreCaseOrLastNameContainsIgnoreCase(name, name, pageable);
List<StudentDTO> dtos = page.stream().map(StudentMapper::toDto).collect(Collectors.toList());
return new PageImpl<>(dtos, pageable, page.getTotalElements());
}


@Override
public Page<StudentDTO> listByCourse(String course, Pageable pageable) {
Page<Student> page = repository.findByCourse(course, pageable);
List<StudentDTO> dtos = page.stream().map(StudentMapper::toDto).collect(Collectors.toList());
return new PageImpl<>(dtos, pageable, page.getTotalElements());
}
}
