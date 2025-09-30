package be.kdg.programming3.projectspring.presentation.converter;

import be.kdg.programming3.projectspring.domain.Genre;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.convert.converter.Converter;

public class GenreConverter implements Converter<String, Genre> {
        Logger logger = LoggerFactory.getLogger(GenreConverter.class);


    @Override
    public Genre convert(String source) {
        logger.info("Choosing the genre of the movie {}", source);
        if (source.toUpperCase().startsWith("A")) return Genre.ACTION;
        if (source.toUpperCase().startsWith("R")) return Genre.ROMANCE;
        if (source.toUpperCase().startsWith("C")) return Genre.COMEDY;
        if (source.toUpperCase().startsWith("H")) return Genre.HORROR;
        if (source.toUpperCase().startsWith("F")) return Genre.FANTASY;
        if (source.toUpperCase().startsWith("S")) return Genre.SCI_FI;
        if (source.toUpperCase().startsWith("T")) return Genre.THRILLER;
        else return null;
    }
}
