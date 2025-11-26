package utils;
 
	 
	import java.io.FileInputStream;
	import org.apache.poi.ss.usermodel.*;
	import org.apache.poi.xssf.usermodel.XSSFWorkbook;
	public class ExcelReader {
	    public static Object[][] getExcelData(String filePath, String sheetName) {
	        Object[][] data = null;
	        try {
	            FileInputStream fis = new FileInputStream(filePath);
	            Workbook wb = new XSSFWorkbook(fis);
	            Sheet sheet = wb.getSheet(sheetName);
	            int rowCount = sheet.getPhysicalNumberOfRows();
	            int colCount = sheet.getRow(0).getLastCellNum();
	            data = new Object[rowCount - 1][colCount];
	            for (int i = 1; i < rowCount; i++) {
	                Row row = sheet.getRow(i);
	                for (int j = 0; j < colCount; j++) {
	                    Cell cell = row.getCell(j);
	                    if (cell == null)
	                        data[i - 1][j] = "";
	                    else
	                        data[i - 1][j] = cell.toString();
	                }
	            }
	            wb.close();
	        } catch (Exception e) {
	            System.out.println("Excel Read Error: " + e.getMessage());
	        }
	        return data;
	    }
	}

 