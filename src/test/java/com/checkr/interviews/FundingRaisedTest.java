package com.checkr.interviews;
import java.util.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test for simple App.
 */

public class FundingRaisedTest{
    private static FundingData dataManager;

    @BeforeAll
    public static void setup() {
        try {
            dataManager = new FundingData();
        } catch (Exception e) {
            fail("Falha ao inicializar o FundingData (arquivo CSV não encontrado/lido): " + e.getMessage());
        }
    }

    /**
     * Rigourous Test :-)
     */
    @Test
    public void testWhereGivenCompany() {
        Map<String, String> options = new HashMap<>();
        options.put("company_name", "Facebook");

        assertEquals(7, dataManager.where(options).size());
    }

    @Test
    public void testWhereGivenCity() {
        Map<String, String> options = new HashMap<>();
        options.put("city", "Tempe");

        assertEquals(3, dataManager.where(options).size());
    }

    @Test
    public void testWhereGivenState() {
        Map<String, String> options = new HashMap<>();
        options.put("state", "CA");

        assertEquals(873, dataManager.where(options).size());
    }

    @Test
    public void testWhereGivenRound() {
        Map<String, String> options = new HashMap<>();
        options.put("round", "a");

        assertEquals(582, dataManager.where(options).size());
    }

    @Test
    public void testMultipleOptions() {
        Map<String, String> options = new HashMap<>();
        options.put("round", "a");
        options.put("company_name", "Facebook");

        assertEquals(1, dataManager.where(options).size());
    }

    @Test
    public void testWhereNotExists() {
        Map<String, String> options = new HashMap<>();
        options.put("company_name", "NotFacebook");

        assertEquals(0, dataManager.where(options).size());
    }

    @Test
    public void testWhereCorrectKeys() {
        Map<String, String> options = new HashMap<String, String> ();
        options.put("company_name", "Facebook");
        Map<String, String> results = dataManager.where(options).get(2);

        if (results.isEmpty()) {
            fail("Resultado vazio!");
        }

        Map<String, String> row = results;

        assertEquals("facebook", row.get("permalink"));
        assertEquals("Facebook", row.get("company_name"));
        assertEquals("450", row.get("number_employees"));
        assertEquals("web", row.get("category"));
        assertEquals("Palo Alto", row.get("city"));
        assertEquals("CA", row.get("state"));
        //assertEquals("1-Oct-07", row.get("funded_date"));
        assertEquals("300000000", row.get("raised_amount"));
        assertEquals("c", row.get("round"));
    }

    @Test
    public void testFindByGivenCompanyName() throws NoSuchEntryException {
        Map<String, String> options = new HashMap<> ();
        options.put("company_name", "Facebook");
        Map<String, String> row = dataManager.findBy(options);

        assertEquals("facebook", row.get("permalink"));
        assertEquals("Facebook", row.get("company_name"));
        assertEquals("450", row.get("number_employees"));
        assertEquals("web", row.get("category"));
        assertEquals("Palo Alto", row.get("city"));
        assertEquals("CA", row.get("state"));
        //assertEquals("1-Sep-04", row.get("funded_date"));
        assertEquals("500000", row.get("raised_amount"));
        assertEquals("angel", row.get("round"));
    }

    @Test
    public void testFindByGivenState() throws NoSuchEntryException {
        Map<String, String> options = new HashMap<String, String> ();
        options.put("state", "CA");
        Map<String, String> row = dataManager.findBy(options);

        assertEquals(row.get("permalink"), "digg");
        assertEquals(row.get("company_name"), "Digg");
        assertEquals(row.get("number_employees"), "60");
        assertEquals(row.get("category"), "web");
        assertEquals(row.get("city"), "San Francisco");
        assertEquals(row.get("state"), "CA");
        //assertEquals(row.get("funded_date"), "1-Dec-06");
        assertEquals(row.get("raised_amount"), "8500000");
        assertEquals(row.get("round"), "b");
    }

    @Test
    public void testFindByMultipleOptions() throws NoSuchEntryException {
        Map<String, String> options = new HashMap<>();
        options.put("company_name", "Facebook");
        options.put("round", "c");
        Map<String, String> row = dataManager.findBy(options);

        assertEquals("facebook", row.get("permalink"));
        assertEquals("Facebook", row.get("company_name"));
        assertEquals("450", row.get("number_employees"));
        assertEquals("web", row.get("category"));
        assertEquals("Palo Alto", row.get("city"));
        assertEquals("CA", row.get("state"));
        //assertEquals("1-Oct-07", row.get("funded_date"));
        assertEquals("300000000", row.get("raised_amount"));
        assertEquals("c", row.get("round"));
    }

    @Test
    public void testFindByNotExists() {
        Map<String, String> options = new HashMap<>();
        options.put("company_name", "NotFacebook");
        options.put("round", "c");

        assertThrows(NoSuchEntryException.class, () -> {
            dataManager.findBy(options);
        });
    }
}