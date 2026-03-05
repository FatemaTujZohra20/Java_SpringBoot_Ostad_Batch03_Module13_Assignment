package com.book01.BookLibraryManagement.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = YearValidator.class)
@Documented
public @interface ValidYear {
    
    // The default error message
    String message() default "Year must be between 1000 and the current year";
    
    // Required by Jakarta Validation API
    Class<?>[] groups() default {};
    
    // Required by Jakarta Validation API
    Class<? extends Payload>[] payload() default {};
}
