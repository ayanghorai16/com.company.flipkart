package com.company.flipkartDemo.utilities;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class BaseClass extends DriverManager{
    public String url;
    public String testDataPath;
    public String UItestSheet;
    public String uploadDocumentNamePath;
    public String documentFolderPath;
    public String downloadPath;
    public String apiTestSheet;

    public void dataReadFromConfig() {
        url = ConfigurationFile.loadProperties("url");
        testDataPath = ConfigurationFile.loadProperties("testDataPath");
        UItestSheet = ConfigurationFile.loadProperties("UItestSheet");
        documentFolderPath = ConfigurationFile.loadProperties("documentFolderPath");
        uploadDocumentNamePath = ConfigurationFile.loadProperties("uploadDocumentNamePath");
        downloadPath = ConfigurationFile.loadProperties("downloadPath");
        apiTestSheet = ConfigurationFile.loadProperties("apiTestSheet");

    }

    public Map<String, Object> readDataFromExcel(String testCaseId, String testSheet) {
        System.out.println(">>>>>>readDataFromExcel");
        Map<String, Object> returnMap = new HashMap<String, Object>();
        Workbook xssfWorkbook;
        try {
            xssfWorkbook = WorkbookFactory.create(new File(testDataPath));
            Sheet xssfSheet = xssfWorkbook.getSheet(testSheet);

            for (Row row : xssfSheet) {
                if (row.getCell(0).getStringCellValue().trim().equals(testCaseId)) {
                    for (Cell cell : row) {
                        returnMap.put(xssfSheet.getRow(0).getCell(cell.getColumnIndex()).getStringCellValue(), cell);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println(returnMap);

        return returnMap;
    }

    /*
    *  protected Map<String,Object> readDataFromExcel(String keyword, String
    *  testDataPath, String testSheet) { Map<String,Object> returnMap = new
    *  HashMap<String, Object>(); XSSFWorkbook hssfWorkbook; try { hssfWorkbook =
    *  new XSSFWorkbook(new FileInputStream(testDataPath)); XSSFSheet hssfSheet =
    *  hssfWorkbook.getSheet(testSheet); for ( Row row:hssfSheet) {
    *  if (row.getCell(0).getStringCellValue().trim().equals(keyword)) {for (Cell
    *  cell:row) { returnMap.put(hssfSheet.getRow(0).getCell(cell.getColumnIndex()).
    *  getStringCellValue(), cell); } } } }catch (Exception e) { e.printStackTrace();
    *  }
    *
    *  System.out.println(returnMap);
    *
    *  return returnMap; }
    */

    public void takeScreenshot(int counter, WebDriver driver) throws IOException {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File screenshotFile = null;
        try {
            screenshotFile = new File( "ScreenShot/step_" + counter + "_" + LocalDateTime.now().getSecond() + ".jpg");
        } catch (Exception e) {
            e.printStackTrace();
        }
        FileUtils.copyFile(src, screenshotFile);
    }

    public static void maximizewindow(WebDriver driver) {
        driver.manage().window().maximize();
    }

    public static void pageLoadTimeOut(WebDriver driver) {
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
    }


    public static void clearCookie(WebDriver driver) {
        driver.manage().deleteAllCookies();
    }

    public void closebrowser(WebDriver driver) {
        if (driver != null) {
            driver.quit();
        }
    }
}
