package de.workshops.dvdshack.repository;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RatingEnumValueConverterTest {
    private final RatingEnumValueConverter converter = new RatingEnumValueConverter();

    @Test
    void convertsAllRatingsInBothDirections() {
        assertConversion(Rating.G, "G");
        assertConversion(Rating.PG, "PG");
        assertConversion(Rating.PG_13, "PG-13");
        assertConversion(Rating.R, "R");
        assertConversion(Rating.NC_17, "NC-17");
    }

    @Test
    void handlesNullAndRejectsUnknownValues() {
        assertThat(converter.convertToDatabaseColumn(null)).isNull();
        assertThat(converter.convertToEntityAttribute(null)).isNull();
        assertThatThrownBy(() -> converter.convertToEntityAttribute("unknown"))
                .isInstanceOf(IllegalStateException.class);
    }

    private void assertConversion(Rating rating, String databaseValue) {
        assertThat(converter.convertToDatabaseColumn(rating)).isEqualTo(databaseValue);
        assertThat(converter.convertToEntityAttribute(databaseValue)).isEqualTo(rating);
    }
}
