package com.javanfood.javanfood.core.validation.validators;

import com.javanfood.javanfood.core.validation.anotations.FileContentType;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public class MediaTypeValidator implements ConstraintValidator<FileContentType, MultipartFile> {

    private List<String> mediaTypes;

    @Override
    public void initialize(FileContentType constraintAnnotation) {
        this.mediaTypes = List.of(constraintAnnotation.types());
    }

    @Override
    public boolean isValid(MultipartFile value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }

        String contentType = value.getContentType();
        return contentType != null && mediaTypes.contains(contentType);
    }

}
