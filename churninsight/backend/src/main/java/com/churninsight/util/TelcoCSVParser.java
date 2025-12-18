package com.churninsight.util;

import com.churninsight.entity.Customer;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Utilidad para parsear CSV del dataset Telco Churn
 * Convierte filas CSV en objetos Customer listos para guardar en BD.
 */
@Component
public class TelcoCSVParser {

    private static final String[] EXPECTED_HEADERS = {
        "customerID", "gender", "SeniorCitizen", "Partner", "Dependents",
        "tenure", "PhoneService", "MultipleLines", "InternetService",
        "OnlineSecurity", "OnlineBackup", "DeviceProtection", "TechSupport",
        "StreamingTV", "StreamingMovies", "Contract", "PaperlessBilling",
        "PaymentMethod", "MonthlyCharges", "TotalCharges", "Churn"
    };

    /**
     * Parsea un archivo CSV de MultipartFile a lista de clientes
     */
    public List<Customer> parseCSV(MultipartFile file) throws IOException {
        List<Customer> customers = new ArrayList<>();

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("El archivo no puede estar vacío");
        }

        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || !originalFilename.endsWith(".csv")) {
            throw new IllegalArgumentException("El archivo debe ser CSV");
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(file.getInputStream()))) {

            CSVFormat csvFormat = CSVFormat.DEFAULT
                    .withFirstRecordAsHeader()
                    .withIgnoreEmptyLines()
                    .withTrim();

            try (CSVParser csvParser = csvFormat.parse(reader)) {
                int lineNumber = 1;
                for (CSVRecord record : csvParser) {
                    try {
                        Customer customer = convertRecordToCustomer(record);
                        customers.add(customer);
                        lineNumber++;
                    } catch (Exception e) {
                        lineNumber++;
                    }
                }
            }
        } catch (IOException e) {
            throw new IOException("Error al leer archivo CSV: " + e.getMessage(), e);
        }

        return customers;
    }

    /**
     * Convierte un registro CSV a entidad Customer
     */
    private Customer convertRecordToCustomer(CSVRecord record) {
        return Customer.builder()
                .customerId(getStringValue(record, "customerID"))
                .gender(getStringValue(record, "gender"))
                .seniorCitizen(getIntValue(record, "SeniorCitizen"))
                .partner(getStringValue(record, "Partner"))
                .dependents(getStringValue(record, "Dependents"))
                .tenure(getIntValue(record, "tenure"))
                .phoneService(getStringValue(record, "PhoneService"))
                .multipleLines(getStringValue(record, "MultipleLines"))
                .internetService(getStringValue(record, "InternetService"))
                .onlineSecurity(getStringValue(record, "OnlineSecurity"))
                .onlineBackup(getStringValue(record, "OnlineBackup"))
                .deviceProtection(getStringValue(record, "DeviceProtection"))
                .techSupport(getStringValue(record, "TechSupport"))
                .streamingTv(getStringValue(record, "StreamingTV"))
                .streamingMovies(getStringValue(record, "StreamingMovies"))
                .contract(getStringValue(record, "Contract"))
                .paperlessBilling(getStringValue(record, "PaperlessBilling"))
                .paymentMethod(getStringValue(record, "PaymentMethod"))
                .monthlyCharges(getBigDecimalValue(record, "MonthlyCharges"))
                .totalCharges(getBigDecimalValue(record, "TotalCharges"))
                .churn(getStringValue(record, "Churn"))
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    private String getStringValue(CSVRecord record, String fieldName) {
        try {
            String value = record.get(fieldName);
            return value == null || value.trim().isEmpty() ? null : value.trim();
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    private Integer getIntValue(CSVRecord record, String fieldName) {
        try {
            String value = getStringValue(record, fieldName);
            return value != null ? Integer.parseInt(value) : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private Float getFloatValue(CSVRecord record, String fieldName) {
        try {
            String value = getStringValue(record, fieldName);
            return value != null ? Float.parseFloat(value) : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private BigDecimal getBigDecimalValue(CSVRecord record, String fieldName) {
        try {
            String value = getStringValue(record, fieldName);
            return value != null && !value.trim().isEmpty() ? new BigDecimal(value) : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private Boolean getBooleanValue(CSVRecord record, String fieldName) {
        try {
            String value = getStringValue(record, fieldName);
            if (value == null) return null;
            return value.equalsIgnoreCase("Yes") || value.equalsIgnoreCase("1");
        } catch (Exception e) {
            return null;
        }
    }
}
