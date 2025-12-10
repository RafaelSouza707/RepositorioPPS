package com.checkr.interviews;

import com.opencsv.CSVReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class FundingData {
    private final List<FundingRecord> allRecords;
    private static final String CSV_FILE_PATH = "startup_funding.csv";

    public FundingData() {
        List<FundingRecord> tempRecords = new ArrayList<>();
        try {
            tempRecords = loadData(CSV_FILE_PATH);
        } catch (IOException e) {
            System.err.println("Aviso: Falha ao carregar o arquivo CSV. Continuaremos com dados vazios: " + e.getMessage());
        }
        this.allRecords = tempRecords;
    }

    private List<FundingRecord> loadData(String filePath) throws IOException {
        List<FundingRecord> records = new ArrayList<>();
        try (CSVReader reader = new CSVReader(new FileReader(filePath))) {
            List<String[]> csvData = reader.readAll();

            if (!csvData.isEmpty()) {
                csvData.remove(0);
            }

            for (String[] row : csvData) {
                records.add(new FundingRecord(row));
            }
        }
        return records;
    }

    public List<Map<String, String>> where(Map<String, String> options) {
        List<FundingRecord> results = this.allRecords.stream()
                .filter(record -> {
                    Map<String, String> map = record.toMap();
                    for (Map.Entry<String, String> e : options.entrySet()) {
                        if (!e.getValue().equals(map.get(e.getKey()))) {
                            return false;
                        }
                    }
                    return true;
                })

                .sorted((a, b) -> b.getFundedDate().compareTo(a.getFundedDate()))
                .collect(Collectors.toList());

        return results.stream()
                .map(FundingRecord::toMap)
                .collect(Collectors.toList());
    }

    public Map<String, String> findBy(Map<String, String> options) throws NoSuchEntryException {
        return this.allRecords.stream()
                .filter(record -> {
                    Map<String, String> map = record.toMap();
                    for (Map.Entry<String, String> e : options.entrySet()) {
                        if (!e.getValue().equals(map.get(e.getKey()))) {
                            return false;
                        }
                    }
                    return true;
                })

                .sorted(Comparator.comparing(FundingRecord::getFundedDate))
                .findFirst()
                .map(FundingRecord::toMap)
                .orElseThrow(NoSuchEntryException::new);
    }
}