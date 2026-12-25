package uts.narkotika.io;

import uts.narkotika.model.Putusan;
import uts.narkotika.struktur.SinglyLinkedList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CsvPutusanParser {

    public static SinglyLinkedList<Putusan> parseFile(String filePath) throws IOException {
        SinglyLinkedList<Putusan> list = new SinglyLinkedList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isHeader = true;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                if (isHeader) {
                    isHeader = false;
                    continue;
                }
                Putusan p = parseLine(line);
                if (p != null) {
                    list.addLast(p);
                }
            }
        }
        return list;
    }

    public static Putusan parseLine(String line) {
        String[] cols = splitCsvLine(line);

        // Format lengkap 16 kolom (data/putusan_50.csv)
        if (cols.length >= 11) {
            String nomor = cols[1].trim();
            int tahun = parseTahun(cols[3].trim());
            String pengadilan = cols[2].trim();
            String jenis = cols[5].trim();
            double berat = parseDoubleSafe(cols[6].trim(), 0.0);
            int pidana = parseIntSafe(cols[10].trim(), 0);
            return new Putusan(nomor, tahun, pengadilan, jenis, berat, pidana);
        }

        // Format ringkas 6 kolom (untuk kompatibilitas unit test lama)
        if (cols.length >= 6) {
            String nomor = cols[0].trim();
            int tahun = parseIntSafe(cols[1].trim(), 0);
            String pengadilan = cols[2].trim();
            String jenis = cols[3].trim();
            double berat = parseDoubleSafe(cols[4].trim(), 0.0);
            int pidana = parseIntSafe(cols[5].trim(), 0);
            return new Putusan(nomor, tahun, pengadilan, jenis, berat, pidana);
        }

        throw new IllegalArgumentException("Format baris CSV tidak valid: " + line);
    }

    private static int parseTahun(String tanggal) {
        if (tanggal.length() >= 4) {
            return parseIntSafe(tanggal.substring(0, 4), 0);
        }
        return 0;
    }

    private static int parseIntSafe(String value, int defaultValue) {
        if (value == null || value.isEmpty()) return defaultValue;
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    private static double parseDoubleSafe(String value, double defaultValue) {
        if (value == null || value.isEmpty()) return defaultValue;
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    private static String[] splitCsvLine(String line) {
        List<String> tokens = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        boolean inQuotes = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                tokens.add(sb.toString());
                sb.setLength(0);
            } else {
                sb.append(c);
            }
        }
        tokens.add(sb.toString());
        return tokens.toArray(new String[0]);
    }
}