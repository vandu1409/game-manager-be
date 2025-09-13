package com.vandu.gameManager.validation;

import com.vandu.gameManager.dto.request.GameRequest;
import com.vandu.gameManager.dto.request.LocalizedNameRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ValidDefaultLanguageValidator implements ConstraintValidator<ValidDefaultLanguage, GameRequest> {

    @Override
    public boolean isValid(GameRequest value, ConstraintValidatorContext context) {
        if (value == null) return true;

        String defaultLang = value.getDefaultLanguage();
        List<LocalizedNameRequest> names = value.getName();
        if (defaultLang == null || names == null) return true;

        Set<String> langs = new HashSet<>();
        boolean found = false;
        for (LocalizedNameRequest n : names) {
            if (n == null) continue;
            String lang = n.getLanguage();
            if (lang != null && lang.equals(defaultLang)) found = true;

            if (lang != null && !langs.add(lang)) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate(
                                "Duplicate language detected: '" + lang + "'"
                        )
                        .addPropertyNode("name")
                        .addConstraintViolation();
                return false;
            }
        }

        if (!found) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(
                            "Default language '" + defaultLang + "' must exist in name list"
                    )
                    .addPropertyNode("defaultLanguage")
                    .addConstraintViolation();
            return false;
        }

        return true;
    }

}