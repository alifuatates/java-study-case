package com.zara.core;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

public final class TestData {
    private TestData(){}

    public static String readCell(String resourceName, int rowIndex, int colIndex) {
        try (InputStream is = Objects.requireNonNull(TestData.class.getClassLoader().getResourceAsStream(resourceName));
             XSSFWorkbook wb = new XSSFWorkbook(is)) {
            Sheet sh = wb.getSheetAt(0);
            Row row = sh.getRow(rowIndex);
            Cell cell = row.getCell(colIndex);
            return cell.getStringCellValue();
        } catch (Exception e) {
            throw new RuntimeException("Excel read error: " + resourceName + " r=" + rowIndex + " c=" + colIndex, e);
        }
    }

    public static void writeTextFile(String relativePath, String content) {
        try {
            Path out = Path.of("target", relativePath);
            Files.createDirectories(out.getParent());
            Files.writeString(out, content, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new RuntimeException("TXT write error: " + relativePath, e);
        }
    }
}
