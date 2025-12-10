package com.checkr.interviews;

import java.util.HashMap;
import java.util.Map;

public class FundingRecord {
    private final String permalink;
    private final String companyName;
    private final String numberEmployees;
    private final String category;
    private final String city;
    private final String state;
    private final String fundedDate;
    private final String raisedAmount;
    private final String raisedCurrency;
    private final String round;

    public FundingRecord(String[] csvRow) {
        this.permalink = csvRow[Filter.PERMALINK.index()];
        this.companyName = csvRow[Filter.COMPANY_NAME.index()];
        this.numberEmployees = csvRow[Filter.NUMBER_EMPLOYEES.index()];
        this.category = csvRow[Filter.CATEGORY.index()];
        this.city = csvRow[Filter.CITY.index()];
        this.state = csvRow[Filter.STATE.index()];
        this.fundedDate = csvRow[Filter.FUNDED_DATE.index()];
        this.raisedAmount = csvRow[Filter.RAISED_AMOUNT.index()];
        this.raisedCurrency = csvRow[Filter.RAISED_CURRENCY.index()];
        this.round = csvRow[Filter.ROUND.index()];
    }

    public String getCompanyName() { return companyName; }
    public String getCity() { return city; }
    public String getState() { return state; }
    public String getRound() { return round; }
    public String getFundedDate() { return fundedDate; }

    public Map<String, String> toMap() {
        Map<String, String> map = new HashMap<>();

        map.put("permalink", permalink);
        map.put("company_name", companyName);
        map.put("number_employees", numberEmployees);
        map.put("category", category);
        map.put("city", city);
        map.put("state", state);
        map.put("funded_date", fundedDate);
        map.put("raised_amount", raisedAmount);
        map.put("raised_currency", raisedCurrency);
        map.put("round", round);
        return map;
    }
}