package com.vandu.gameManager.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Documented
@Constraint(validatedBy = ValidDefaultLanguageValidator.class)
@Target({TYPE})
@Retention(RUNTIME)
public @interface ValidDefaultLanguage {
    String message() default "defaultLanguage must exist in names";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
