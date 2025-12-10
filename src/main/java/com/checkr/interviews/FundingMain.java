package com.checkr.interviews;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FundingMain {
    public static void main(String[] args) {
        FundingData dataManager = new FundingData();

        Map<String, String> optionsWhere = new HashMap<>();
        optionsWhere.put("Company_name", "Facebook");
        optionsWhere.put("round", "a");

        List<Map<String, String>> results = dataManager.where(optionsWhere);

        System.out.println("Numero de resultados encotrados: " + results.size());

        try {
            Map<String, String> optionsFinBy = new HashMap<>();

            Map<String, String> result = dataManager.findBy(optionsFinBy);

            System.out.println("Registro encontrado: " + result);
        } catch (NoSuchEntryException e) {
            System.out.println("Nenhum registro encontrado para os criterios de findBy.");
        }
    }
}
