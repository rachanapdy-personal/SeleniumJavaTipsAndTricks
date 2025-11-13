

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
public class ExcelUtils {
    public static String getCellData(String filePath, String sheetName, int rowNum, int colNum) {
        String cellData = "";
        try {
            FileInputStream fis = new FileInputStream(filePath);
            Workbook workbook = new XSSFWorkbook(fis);
            Sheet sheet = workbook.getSheet(sheetName);
            Cell cell = sheet.getRow(rowNum).getCell(colNum);

            cellData = cell.getStringCellValue();

            workbook.close();
            fis.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return cellData;
    }
}
