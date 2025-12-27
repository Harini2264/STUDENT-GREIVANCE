package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.repository.GrievanceCategoryRepository;

@Service
public class GrievanceCategoryServiceImpl implements GrievanceCategoryService {

    @Autowired
    private GrievanceCategoryRepository grievanceCategoryRepository;

    public GrievanceCategory addCategory(GrievanceCategory category) {
        return grievanceCategoryRepository.save(category);
    }

    public List<GrievanceCategory> getAllCategories() {
        return grievanceCategoryRepository.findAll();
    }

    public GrievanceCategory getCategoryById(Long id) {
        return grievanceCategoryRepository.findById(id).orElse(null);
    }

    public GrievanceCategory updateCategory(Long id, GrievanceCategory category) {
        GrievanceCategory existing = grievanceCategoryRepository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }
        existing.setCategoryName(category.getCategoryName());
        existing.setDescription(category.getDescription());
        return grievanceCategoryRepository.save(existing);
    }

    public List<GrievanceCategory> searchCategories(String keyword) {
        return grievanceCategoryRepository
                .findByCategoryNameContainingIgnoreCase(keyword);
    }
}
