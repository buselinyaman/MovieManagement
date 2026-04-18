package com.sau.mm.service;

import com.sau.mm.dto.ClassificationDTO;
import com.sau.mm.exception.ErrorMessages;
import com.sau.mm.exception.ResourceNotFoundException;
import com.sau.mm.model.Classification;
import com.sau.mm.repository.ClassificationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ClassificationServiceImpl implements ClassificationService {

    private final ClassificationRepository classificationRepository;

    public ClassificationServiceImpl(ClassificationRepository classificationRepository) {
        this.classificationRepository = classificationRepository;
    }

    @Override
    public List<ClassificationDTO> getAllClassifications() {
        return classificationRepository.findAll().stream()
                .map(Classification::viewAsClassificationDTO)
                .toList();
    }

    @Override
    public ClassificationDTO createClassification(Classification classification) {
        if (classification.getDate() == null) {
            classification.setDate(LocalDate.now());
        }

        Classification saved = classificationRepository.save(classification);

        org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(ClassificationServiceImpl.class);
        org.springframework.security.core.Authentication authentication =
                org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        String username = authentication != null ? authentication.getName() : "anonymous";

        logger.info("New classification created by user: {} | classificationId={} | movie={} | category={}",
                username,
                saved.getId(),
                saved.getMovie() != null ? saved.getMovie().getTitle() : "null",
                saved.getCategory() != null ? saved.getCategory().getName() : "null");

        return saved.viewAsClassificationDTO();
    }

    @Override
    public ClassificationDTO getClassificationById(long id) {
        return classificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        ErrorMessages.ERROR_CLASSIFICATION_NOT_FOUND + ": " + id))
                .viewAsClassificationDTO();
    }

    @Override
    public ClassificationDTO updateClassification(long id, Classification classification) {
        Classification existingClassification = classificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        ErrorMessages.ERROR_CLASSIFICATION_NOT_FOUND + ": " + id));

        existingClassification.setMovie(classification.getMovie());
        existingClassification.setCategory(classification.getCategory());

        if (classification.getDate() != null) {
            existingClassification.setDate(classification.getDate());
        }

        return classificationRepository.save(existingClassification).viewAsClassificationDTO();
    }

    @Override
    public void deleteClassification(long id) {
        Classification existingClassification = classificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        ErrorMessages.ERROR_CLASSIFICATION_NOT_FOUND + ": " + id));

        classificationRepository.delete(existingClassification);
    }
}