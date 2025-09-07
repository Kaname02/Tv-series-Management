package tv.series.management.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import tv.series.management.Series;

public class SeriesTest {

    private Series series;

    @BeforeEach
    void setUp() {
        series = new Series("Test Series", "Drama", 3, "16", 2023);
    }

    @Test
    void testSeriesCreation() {
        assertNotNull(series);
        assertEquals("Test Series", series.getTitle());
        assertEquals("Drama", series.getGenre());
        assertEquals(3, series.getSeasons());
        assertEquals("16", series.getAgeRestriction());
        assertEquals(2023, series.getReleaseYear());
    }

    @Test
    void testSettersAndGetters() {
        series.setTitle("New Title");
        series.setGenre("Comedy");
        series.setSeasons(5);
        series.setAgeRestriction("12");
        series.setReleaseYear(2024);

        assertEquals("New Title", series.getTitle());
        assertEquals("Comedy", series.getGenre());
        assertEquals(5, series.getSeasons());
        assertEquals("12", series.getAgeRestriction());
        assertEquals(2024, series.getReleaseYear());
    }

    @Test
    void testToString() {
        String expected = "Title: Test Series, Genre: Drama, Seasons: 3, Age Restriction: 16, Release Year: 2023";
        assertEquals(expected, series.toString());
    }
}