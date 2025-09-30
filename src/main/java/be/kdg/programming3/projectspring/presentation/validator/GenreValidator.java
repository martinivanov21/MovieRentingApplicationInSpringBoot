package be.kdg.programming3.projectspring.presentation.validator;

import be.kdg.programming3.projectspring.domain.Genre;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class GenreValidator  implements ConstraintValidator<ValidGenre, Genre> {
    @Override
    public boolean isValid(Genre genre, ConstraintValidatorContext constraintValidatorContext) {
        if (genre == null) {
            return false; // null is invalid
        }
        return genre.getName() != null && !genre.getName().trim().isEmpty();
    }
}
