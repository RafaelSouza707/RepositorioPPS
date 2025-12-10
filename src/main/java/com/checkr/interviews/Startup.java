package com.checkr.interviews;

import java.util.ArrayList;
import java.util.List;

public class Startup {
    private final String permalink;
    private final String companyName;
    private final String numberEmployees;
    private final String category;
    private final String city;
    private final String state;

    private final List<FundingRecord> fundingRecords;

    public Startup(String permalink, String companyName, String numberEmployees,
                   String category, String city, String state) {
        this.permalink = permalink;
        this.companyName = companyName;
        this.numberEmployees = numberEmployees;
        this.category = category;
        this.city = city;
        this.state = state;
        this.fundingRecords = new ArrayList<>();
    }

    public void addFunding(FundingRecord record) {
        fundingRecords.add(record);
    }

    public List<FundingRecord> getFundingRecords() {
        return fundingRecords;
    }

    public String getCompanyName() { return companyName; }
    public String getCity() { return city; }
    public String getState() { return state; }

    @Override
    public String toString() {
        return "Startup{" +
                "companyName='" + companyName + '\'' +
                ", city='" + city + '\'' +
                ", state='" + state + '\'' +
                ", fundingRecords=" + fundingRecords.size() +
                '}';
    }
}
