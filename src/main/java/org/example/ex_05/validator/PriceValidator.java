package org.example.ex_05.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.ex_05.model.dto.TourDto;

public class PriceValidator implements ConstraintValidator<ValidPrice, TourDto> {

    @Override
    public boolean isValid(TourDto dto, ConstraintValidatorContext context) {

        if (dto == null) return true;

        if (dto.getAdultPrice() == null || dto.getChildPrice() == null) {
            return true;
        }

        if (dto.getChildPrice() > dto.getAdultPrice()) {

            context.disableDefaultConstraintViolation();

            context.buildConstraintViolationWithTemplate("Giá trẻ em phải <= giá người lớn")
                    .addPropertyNode("childPrice")
                    .addConstraintViolation();

            return false;
        }

        return true;
    }
}


