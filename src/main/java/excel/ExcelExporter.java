/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package excel;

import model.Tarea;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.nio.file.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.*;
import java.util.*;

public class ExcelExporter {
    
    public static void guardarTarea(Tarea tarea) {
    try {
        String folderPath = System.getProperty("user.home") + File.separator + "Desktop" + File.separator + "Tareas";
        Files.createDirectories(Paths.get(folderPath));

        LocalDate fecha = tarea.getFecha();
        LocalDate lunes = fecha.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        LocalDate domingo = fecha.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));

        String nombreArchivo = String.format("tareas_%s_a_%s.xlsx",
                lunes.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")),
                domingo.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));

        String fileName = folderPath + File.separator + nombreArchivo;

        File file = new File(fileName);
        Workbook workbook;
        Sheet sheet;
        boolean archivoNuevo = !file.exists();

        if (archivoNuevo) {
            workbook = new XSSFWorkbook();
            sheet = workbook.createSheet("Tareas");

            // Estilo de encabezado
            CellStyle headerStyle = workbook.createCellStyle();
            Font font = workbook.createFont();
            font.setBold(true);
            headerStyle.setFont(font);
            headerStyle.setAlignment(HorizontalAlignment.CENTER);
            headerStyle.setFillForegroundColor(IndexedColors.LIGHT_CORNFLOWER_BLUE.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            headerStyle.setBorderBottom(BorderStyle.THIN);
            headerStyle.setBorderTop(BorderStyle.THIN);
            headerStyle.setBorderLeft(BorderStyle.THIN);
            headerStyle.setBorderRight(BorderStyle.THIN);

            // Crear encabezado
            Row header = sheet.createRow(0);
            String[] columnas = {"Fecha", "Área", "Base", "Estado", "Remoto", "Descripción"};
            for (int i = 0; i < columnas.length; i++) {
                Cell cell = header.createCell(i);
                cell.setCellValue(columnas[i]);
                cell.setCellStyle(headerStyle);
            }

        } else {
            try (FileInputStream fis = new FileInputStream(file)) {
                workbook = new XSSFWorkbook(fis);
            }
            sheet = workbook.getSheetAt(0);
        }

        // Estilo común para datos
        CellStyle borderStyle = workbook.createCellStyle();
        borderStyle.setBorderBottom(BorderStyle.THIN);
        borderStyle.setBorderTop(BorderStyle.THIN);
        borderStyle.setBorderLeft(BorderStyle.THIN);
        borderStyle.setBorderRight(BorderStyle.THIN);

        // Agregar la tarea
        int lastRow = sheet.getLastRowNum();
        Row newRow = sheet.createRow(lastRow + 1);
        newRow.createCell(0).setCellValue(tarea.getFecha().toString());
        newRow.createCell(1).setCellValue(tarea.getArea());
        newRow.createCell(2).setCellValue(tarea.getBase());
        newRow.createCell(3).setCellValue(tarea.getEstado());
        newRow.createCell(4).setCellValue(tarea.isRemoto() ? "Sí" : "No");
        newRow.createCell(5).setCellValue(tarea.getDescripcion());

        // Aplicar estilo a cada celda
        for (int i = 0; i <= 5; i++) {
            newRow.getCell(i).setCellStyle(borderStyle);
        }

        // Autoajustar ancho de columnas
        for (int i = 0; i <= 5; i++) {
            sheet.autoSizeColumn(i);
        }

        try (FileOutputStream fos = new FileOutputStream(file)) {
            workbook.write(fos);
        }
        workbook.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}

}