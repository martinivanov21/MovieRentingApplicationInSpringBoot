package be.kdg.programming3.projectspring.presentation.converter;

import be.kdg.programming3.projectspring.domain.Genre;
import jakarta.persistence.AttributeConverter;

public class GenreAttributeConverter implements AttributeConverter<Genre, String> {

    @Override
    public String convertToDatabaseColumn(Genre genre) {
        if (genre == null)  return null;
        return genre.getName(); // the name of the enum is saved in the DB
    }

    @Override
    public Genre convertToEntityAttribute(String s) {
        if (s == null || s.isBlank()) return null;
        for (Genre genre : Genre.values()) {
            if (genre.getName().equalsIgnoreCase(s)) {
                return genre;
            }
        }
        throw new IllegalArgumentException("Genre not found:"  +s);
    }
}
