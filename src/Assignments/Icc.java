package Assignments;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class Icc {
    public static void main(String[] args) throws IOException {
        // Set up WebDriver (Ensure the path to chromedriver is correct)
        //System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
        WebDriver driver = new ChromeDriver();

        try {
            // Step 1: Navigate to the ICC Cricket website
            driver.get("https://www.icc-cricket.com/rankings");

            // Maximize the browser window
            driver.manage().window().maximize();

            // Step 2: Click on the "Ranking" link
            driver.findElement(By.linkText("Rankings")).click();

            // Wait for the rankings page to load (implicit wait can also be used)
            Thread.sleep(3000);

            // Step 3: Locate the desired table (Example: Men's ODI Teams Rankings)
            WebElement table = driver.findElement(By.cssSelector(".table-responsive tbody"));

            // Extract rows and cells
            List<WebElement> rows = table.findElements(By.tagName("tr"));

            // Step 4: Create a new Excel workbook and sheet
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("Rankings");

            // Step 5: Loop through the rows and cells to write to Excel
            int rowIndex = 0;
            for (WebElement row : rows) {
                List<WebElement> cells = row.findElements(By.tagName("td"));
                Row excelRow = sheet.createRow(rowIndex++);

                int cellIndex = 0;
                for (WebElement cell : cells) {
                    Cell excelCell = excelRow.createCell(cellIndex++);
                    excelCell.setCellValue(cell.getText());
                }
            }

            // Step 6: Write the workbook to a file
            try (FileOutputStream fileOut = new FileOutputStream("ICC_Rankings.xlsx")) {
                workbook.write(fileOut);
            }

            System.out.println("Table data has been written to ICC_Rankings.xlsx");

            // Close the workbook
            workbook.close();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Step 7: Quit the browser
            driver.quit();
        }
    }
}


