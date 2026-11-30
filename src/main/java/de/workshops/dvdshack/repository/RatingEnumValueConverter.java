package de.workshops.dvdshack.repository;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class RatingEnumValueConverter implements AttributeConverter<Rating, String> {
    @Override
    public Rating convertToEntityAttribute(String relationalForm) {
        if (relationalForm == null) {
            return null;
        }
        return switch (relationalForm) {
            case "G" -> Rating.G;
            case "PG" -> Rating.PG;
            case "PG-13" -> Rating.PG_13;
            case "R" -> Rating.R;
            case "NC-17" -> Rating.NC_17;
            default -> throw new IllegalStateException("Unexpected value: " + relationalForm);
        };
    }

    @Override
    public String convertToDatabaseColumn(Rating domainForm) {
        if (domainForm == null) {
            return null;
        }
        return switch (domainForm) {
            case G -> "G";
            case PG -> "PG";
            case PG_13 -> "PG-13";
            case R -> "R";
            case NC_17 -> "NC-17";
        };
    }
}
