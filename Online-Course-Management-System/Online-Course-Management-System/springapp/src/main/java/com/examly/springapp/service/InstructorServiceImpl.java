package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Instructor;
import com.examly.springapp.repository.InstructorRepo;

@Service
public class InstructorServiceImpl implements InstructorService {

    private final InstructorRepo instructorRepo;

    // Constructor Injection (preferred over @Autowired on fields)
    @Autowired
    public InstructorServiceImpl(InstructorRepo instructorRepo) {
        this.instructorRepo = instructorRepo;
    }

    @Override
    public Instructor saveInstructor(Instructor instructor) {
        return instructorRepo.save(instructor);
    }

    @Override
    public List<Instructor> getAllInstructors() {
        return instructorRepo.findAll();
    }

    @Override
    public Instructor getInstructorById(Long id) {
        return instructorRepo.findById(id).orElse(null);
    }

    @Override
    public Instructor updateInstructor(Long id, Instructor instructor) {
        return instructorRepo.findById(id).map(existing -> {
            existing.setInstructorName(instructor.getInstructorName());
            existing.setEmail(instructor.getEmail());
            existing.setPhoneNumber(instructor.getPhoneNumber());
            existing.setSpecialization(instructor.getSpecialization());
            return instructorRepo.save(existing);
        }).orElse(null);
    }

    @Override
    public boolean deleteInstructor(Long id) {
        if (instructorRepo.existsById(id)) {
            instructorRepo.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public List<Instructor> getInstructorsBySpecialization(String specialization) {
        return instructorRepo.findBySpecialization(specialization);
    }

    @Override
public Page<Instructor> getInstructorsWithPagination(int pageNo, int pageSize) {
    // Convert pageNo to 0-based index
    int pageIndex = pageNo > 0 ? pageNo - 1 : 0;
    return instructorRepo.findAll(PageRequest.of(pageIndex, pageSize));
}

}
