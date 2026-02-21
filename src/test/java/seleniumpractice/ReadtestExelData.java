package seleniumpractice;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadtestExelData {
	

	public static void main(String[] args) throws IOException {
		
		File file = new File("C:\\Users\\Shree\\eclipse-workspace\\com.rohit.java\\src\\test\\resources\\testData.xlsx");
		
		
		FileInputStream inputfile= new FileInputStream(file);
		
		XSSFWorkbook workbook=new XSSFWorkbook(inputfile);
		
		XSSFSheet sheet= workbook.getSheet("testdata");
		
		
		
		XSSFRow row =sheet.getRow(0);
		
		
		
		int lastcell=row.getLastCellNum();
		
		int lastrow=sheet.getLastRowNum();
		
		
		for(int i=0; i<=lastrow; i++) {
			
			XSSFRow firstrow=sheet.getRow(i);
			   
			 
			for(int j=1; j<lastcell;j++) {
			
			
			XSSFCell cell=firstrow.getCell(j);
			
			  
			System.out.print(cell.toString() + "\t");
				
					}
			
		 System.out.println();
	}
		
		workbook.close();
		inputfile.close();
		
}
}
