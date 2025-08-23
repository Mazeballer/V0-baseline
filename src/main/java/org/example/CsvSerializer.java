package org.example;

import java.util.List;

public class CsvSerializer {

    public String toCsv(List<Product> products) {
        StringBuilder sb = new StringBuilder();
        sb.append("id,name,quantity,price\n");
        for (Product p : products) {
            sb.append(csv(p.getId())).append(",")
                    .append(csv(p.getName())).append(",")
                    .append(p.getQuantity()).append(",")
                    .append(String.format("%.2f", p.getPrice()))
                    .append("\n");
        }
        return sb.toString();
    }

    private String csv(String v) {
        if (v == null) return "";
        boolean needQuotes = v.contains(",") || v.contains("\"") || v.contains("\n") || v.contains("\r");
        String escaped = v.replace("\"", "\"\"");
        return needQuotes ? "\"" + escaped + "\"" : escaped;
    }
}
