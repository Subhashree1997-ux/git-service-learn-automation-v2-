package com.sample;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Employee {
public static void main(String[] args) throws IOException {

	//file
	File f=new File("C:\\Users\\subha\\eclipse-workspace\\SampleProject\\Excel\\EmployeeCardinality.xlsx");
	
	FileInputStream stream=new FileInputStream(f);
	//Workbook(Interface)
	Workbook book=new XSSFWorkbook(stream);
	
	Sheet createSheet = book.createSheet("login data");
	
	Row createRow = createSheet.createRow(0);
	
	Cell createCell = createRow.createCell(0);
	
	createCell.setCellValue("FirstName");
	
	Cell createCell2 = createRow.createCell(1);
	createCell2.setCellValue("LastName");
	
	Row createRow2 = createSheet.createRow(1);
	Cell createCell3 = createRow2.createCell(0);
	createCell3.setCellValue("Ajicha");
	
	
	FileOutputStream stream1=new FileOutputStream(f);
	
    book.write(stream1);
	
	
	
}
}
