package util;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Properties;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;

public class Utilities {

	public static String getProperty(String key) {

		File file = new File("src/test/resources/userData.properties");
		Properties properties = null;
		try {
			FileInputStream fileInputStream = new FileInputStream(file);
			properties = new Properties();
			properties.load(fileInputStream);

		} catch (IOException e) {
			e.printStackTrace();
		}

		return properties.getProperty(key);
	}

	public static ArrayList<Object> readExcelData(String sheetName)
			throws org.apache.poi.openxml4j.exceptions.InvalidFormatException {
		File file = new File("src/test/resources/userregistration.xlsx");

		ArrayList<Object> userData = new ArrayList<>();
		XSSFWorkbook xssfWorkbook = null;

		try {

			xssfWorkbook = new XSSFWorkbook(file);
			XSSFSheet sheet = xssfWorkbook.getSheet(sheetName);

			int lastRow = sheet.getLastRowNum();

			for (int i = 1; i <= lastRow; i++) {

				XSSFRow row = sheet.getRow(i);

				int lastCellNumber = row.getLastCellNum();

				for (int j = 0; j < lastCellNumber; j++) {

					XSSFCell cell = row.getCell(j);

					if (cell.getCellType() == CellType.NUMERIC) {
						userData.add(cell.getNumericCellValue());
					}

					if (cell.getCellType() == CellType.STRING) {
						userData.add(cell.getStringCellValue());
					}

				}

			}

		} catch (InvalidFormatException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				xssfWorkbook.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		return userData;
	}

}
