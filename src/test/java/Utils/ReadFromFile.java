package Utils;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;

public class ReadFromFile {

    private static String testData = System.getProperty("user.dir")+"/src/test/java/TestData/testData.xlsx";

    public static DataFormatter dataFormatter = new DataFormatter();

    // Default test credentials (used when Excel file is not found)
    public static String email = "ngomakhanyi88@gmail.com";
    public static String password = "Khanyisile@21";

    static {
        try {
            File file = new File(testData);
            if (file.exists()) {
                FileInputStream fs = new FileInputStream(testData);
                XSSFWorkbook workbook = new XSSFWorkbook(fs);
                XSSFSheet sheet = workbook.getSheet("login");
                
                if (sheet != null && sheet.getRow(1) != null) {
                    email = sheet.getRow(1).getCell(0).getStringCellValue();
                    password = dataFormatter.formatCellValue(sheet.getRow(1).getCell(1));
                }
                fs.close();
                workbook.close();
            }
        } catch (Exception e) {
            System.out.println("Warning: Could not read Excel file, using default test credentials: " + e.getMessage());
        }
    }

}
