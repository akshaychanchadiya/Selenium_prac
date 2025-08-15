import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


import java.io.FileInputStream;

public class DDT_test {

    public static void main(String[] args) throws Exception {

        String filePath = "D:\\API Testing\\Workspace\\Selenium_prac\\DDT_Test.xlsx";
        String sheetName = "Sheet1";

        readExcel(filePath, sheetName);

    }

    public static void readExcel (String filePath, String sheetName) throws Exception {

        FileInputStream fis = new FileInputStream(filePath);
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheet(sheetName);
        int rows = sheet.getLastRowNum();
        int cols = sheet.getRow(0).getLastCellNum();


        for (int i = 1; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                Cell cell = sheet.getRow(i).getCell(j);

                System.out.println(cell.getStringCellValue());
            }
        }
        workbook.close();




    }
}
