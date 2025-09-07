package tv.series.management.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import tv.series.management.SeriesModel;

public class SeriesModelTest {

    private SeriesModel series;

    @BeforeEach
    void setUp() {
        series = new SeriesModel("S001", "Test Series", "12", "24");
    }

    @Test
    void testSeriesModelCreation() {
        assertNotNull(series);
        assertEquals("S001", series.Seriesid);
        assertEquals("Test Series", series.SeriesName);
        assertEquals("12", series.SeriesAge);
        assertEquals("24", series.SeriesNumberOfEpisodes);
    }

    @Test
    void testToString() {
        String expected = "Series ID: S001, Name: Test Series, Age Restriction: 12, Episodes: 24";
        assertEquals(expected, series.toString());
    }
}