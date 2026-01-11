package Apachepoidemo;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

//ExcelFile-->Workbook-->Sheets-->Rows-->Cells

public class ReadindexcelDemo {

	public static void main(String[] args) throws IOException {
		
		FileInputStream file=new FileInputStream("C:\\Automation\\myworkspace\\Seleniumwebdriver\\newselenium\\testdata1\\data.xlsx");
		XSSFWorkbook Workbook=new XSSFWorkbook(file);
		XSSFSheet sheet=Workbook.getSheet("Sheet1");
		
		int totalRows=sheet.getLastRowNum();
		
		int totalCells=sheet.getRow(1).getLastCellNum();
		
		System.out.println("numberofrows:"+ totalRows);
		System.out.println("numberofcells:"+ totalCells);
		
		for(int r=0;r<=totalRows;r++) {
			
			XSSFRow currentrow=sheet.getRow(r);
			
			for(int c=0;c<totalCells;c++) {
			
			XSSFCell cell=currentrow.getCell(c);
			System.out.print(cell.toString()+"\t");
			}
			System.out.println();
		}
		
		Workbook.close();
		file.close();

	}

}
