package org.example.ex_05.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.ex_05.model.dto.TourDto;

import java.time.LocalDate;

public class DateValidator implements ConstraintValidator<ValidDate, TourDto> {

    @Override
    public boolean isValid(TourDto dto, ConstraintValidatorContext context) {

        if (dto == null) return true;

        if (dto.getStartDate() == null || dto.getEndDate() == null) {
            return true;
        }

        boolean valid = true;

        if (dto.getStartDate().isBefore(LocalDate.now())) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Ngày khởi hành phải >= hôm nay")
                    .addPropertyNode("startDate")
                    .addConstraintViolation();
            valid = false;
        }

        if (dto.getEndDate().isBefore(dto.getStartDate())) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Ngày kết thúc phải sau ngày khởi hành")
                    .addPropertyNode("endDate")
                    .addConstraintViolation();
            valid = false;
        }

        return valid;
    }
}

