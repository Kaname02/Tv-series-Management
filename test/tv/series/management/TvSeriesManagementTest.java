package tv.series.management.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import tv.series.management.TvSeriesManagement;
import tv.series.management.SeriesModel;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import org.junit.jupiter.api.AfterEach;

public class TvSeriesManagementTest {

    private TvSeriesManagement tvSeriesManagement;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private final InputStream originalIn = System.in;

    @BeforeEach
    void setUp() {
        tvSeriesManagement = new TvSeriesManagement();
        System.setOut(new PrintStream(outputStream));
        
        // Clear the static seriesList before each test
        try {
            java.lang.reflect.Field field = TvSeriesManagement.class.getDeclaredField("seriesList");
            field.setAccessible(true);
            @SuppressWarnings("unchecked")
            ArrayList<SeriesModel> seriesList = (ArrayList<SeriesModel>) field.get(null);
            seriesList.clear();
            
            // Add some test data
            seriesList.add(new SeriesModel("S001", "Breaking Bad", "16", "62"));
            seriesList.add(new SeriesModel("S002", "Stranger Things", "13", "34"));
            seriesList.add(new SeriesModel("S003", "The Crown", "12", "40"));
        } catch (Exception e) {
            fail("Failed to set up test: " + e.getMessage());
        }
    }

    @Test
    void TestSearchSeries() {
        // Prepare input
        String input = "S002";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        // Use reflection to access private method
        try {
            java.lang.reflect.Method method = TvSeriesManagement.class.getDeclaredMethod("searchForSeries", java.util.Scanner.class);
            method.setAccessible(true);
            
            // Create scanner with test input
            java.util.Scanner scanner = new java.util.Scanner(System.in);
            method.invoke(null, scanner);
            
            String output = outputStream.toString();
            assertTrue(output.contains("Series found"));
            assertTrue(output.contains("Stranger Things"));
            assertTrue(output.contains("S002"));
            
            scanner.close();
        } catch (Exception e) {
            fail("Test failed: " + e.getMessage());
        }
    }

    @Test
    void TestSearchSeries_SeriesNotFound() {
        String input = "S999";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        try {
            java.lang.reflect.Method method = TvSeriesManagement.class.getDeclaredMethod("searchForSeries", java.util.Scanner.class);
            method.setAccessible(true);
            
            java.util.Scanner scanner = new java.util.Scanner(System.in);
            method.invoke(null, scanner);
            
            String output = outputStream.toString();
            assertTrue(output.contains("No series found"));
            assertTrue(output.contains("S999"));
            
            scanner.close();
        } catch (Exception e) {
            fail("Test failed: " + e.getMessage());
        }
    }

    @Test
    void TestUpdateSeries() {
        String input = "S002\n1\nUpdated Series Name\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        try {
            java.lang.reflect.Method method = TvSeriesManagement.class.getDeclaredMethod("updateSeries", java.util.Scanner.class);
            method.setAccessible(true);
            
            java.util.Scanner scanner = new java.util.Scanner(System.in);
            method.invoke(null, scanner);
            
            String output = outputStream.toString();
            assertTrue(output.contains("Series found"));
            assertTrue(output.contains("Series name updated successfully"));
            
            // Verify the update actually happened
            java.lang.reflect.Field field = TvSeriesManagement.class.getDeclaredField("seriesList");
            field.setAccessible(true);
            @SuppressWarnings("unchecked")
            ArrayList<SeriesModel> seriesList = (ArrayList<SeriesModel>) field.get(null);
            
            SeriesModel updatedSeries = seriesList.stream()
                .filter(s -> s.Seriesid.equals("S002"))
                .findFirst()
                .orElse(null);
            
            assertNotNull(updatedSeries);
            assertEquals("Updated Series Name", updatedSeries.SeriesName);
            
            scanner.close();
        } catch (Exception e) {
            fail("Test failed: " + e.getMessage());
        }
    }

    @Test
    void TestDeleteSeries() {
        String input = "S002\nyes\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        try {
            java.lang.reflect.Method method = TvSeriesManagement.class.getDeclaredMethod("deleteSeries", java.util.Scanner.class);
            method.setAccessible(true);
            
            java.util.Scanner scanner = new java.util.Scanner(System.in);
            method.invoke(null, scanner);
            
            String output = outputStream.toString();
            assertTrue(output.contains("deleted successfully"));
            
            // Verify the series was actually deleted
            java.lang.reflect.Field field = TvSeriesManagement.class.getDeclaredField("seriesList");
            field.setAccessible(true);
            @SuppressWarnings("unchecked")
            ArrayList<SeriesModel> seriesList = (ArrayList<SeriesModel>) field.get(null);
            
            SeriesModel deletedSeries = seriesList.stream()
                .filter(s -> s.Seriesid.equals("S002"))
                .findFirst()
                .orElse(null);
            
            assertNull(deletedSeries);
            assertEquals(2, seriesList.size());
            
            scanner.close();
        } catch (Exception e) {
            fail("Test failed: " + e.getMessage());
        }
    }

    @Test
    void TestDeleteSeries_SeriesNotFound() {
        String input = "S999\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        try {
            java.lang.reflect.Method method = TvSeriesManagement.class.getDeclaredMethod("deleteSeries", java.util.Scanner.class);
            method.setAccessible(true);
            
            java.util.Scanner scanner = new java.util.Scanner(System.in);
            method.invoke(null, scanner);
            
            String output = outputStream.toString();
            assertTrue(output.contains("No series found"));
            
            // Verify no series were deleted
            java.lang.reflect.Field field = TvSeriesManagement.class.getDeclaredField("seriesList");
            field.setAccessible(true);
            @SuppressWarnings("unchecked")
            ArrayList<SeriesModel> seriesList = (ArrayList<SeriesModel>) field.get(null);
            
            assertEquals(3, seriesList.size());
            
            scanner.close();
        } catch (Exception e) {
            fail("Test failed: " + e.getMessage());
        }
    }

    @Test
    void TestSeriesAgeRestriction_AgeValid() {
        String input = "12\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        try {
            java.lang.reflect.Method method = TvSeriesManagement.class.getDeclaredMethod("getValidAgeRestriction", java.util.Scanner.class);
            method.setAccessible(true);
            
            java.util.Scanner scanner = new java.util.Scanner(System.in);
            String result = (String) method.invoke(null, scanner);
            
            assertEquals("12", result);
            
            scanner.close();
        } catch (Exception e) {
            fail("Test failed: " + e.getMessage());
        }
    }

    @Test
    void TestSeriesAgeRestriction_SeriesAgeInValid() {
        String input = "20\n5\n"; // First invalid, then valid
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        try {
            java.lang.reflect.Method method = TvSeriesManagement.class.getDeclaredMethod("getValidAgeRestriction", java.util.Scanner.class);
            method.setAccessible(true);
            
            java.util.Scanner scanner = new java.util.Scanner(System.in);
            String result = (String) method.invoke(null, scanner);
            
            // Should return the valid input (5)
            assertEquals("5", result);
            
            String output = outputStream.toString();
            assertTrue(output.contains("You have entered an incorrect series age"));
            
            scanner.close();
        } catch (Exception e) {
            fail("Test failed: " + e.getMessage());
        }
    }

    @Test
    void TestSeriesAgeRestriction_NonNumericInput() {
        String input = "abc\n10\n"; // First invalid (non-numeric), then valid
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        try {
            java.lang.reflect.Method method = TvSeriesManagement.class.getDeclaredMethod("getValidAgeRestriction", java.util.Scanner.class);
            method.setAccessible(true);
            
            java.util.Scanner scanner = new java.util.Scanner(System.in);
            String result = (String) method.invoke(null, scanner);
            
            // Should return the valid input (10)
            assertEquals("10", result);
            
            String output = outputStream.toString();
            assertTrue(output.contains("You have entered an incorrect series age"));
            
            scanner.close();
        } catch (Exception e) {
            fail("Test failed: " + e.getMessage());
        }
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
        System.setIn(originalIn);
    }
}