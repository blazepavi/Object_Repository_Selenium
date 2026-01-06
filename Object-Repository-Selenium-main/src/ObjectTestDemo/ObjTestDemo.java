package ObjectTestDemo;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

//ADD THIS IMPORT
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Cell;


import obj.Utility.ConfigFileReader;

public class ObjTestDemo {

	@Test
	public void ConfigRead() throws IOException {
		
		
		
		
		
		
		ConfigFileReader config = new ConfigFileReader();
		System.setProperty("webdriver.edge.driver", config.getEdgePath());
		WebDriver driver = new EdgeDriver();
		driver.get(config.getAppUrl());
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		    
		
			
			String raw = config.getExcelPath();
			String excelPath = raw
			        .trim()
			        .replace("\"", "")    
			        .replace(";", "");    

			Path excel = java.nio.file.Paths.get(excelPath); 

	
          try (FileInputStream fis = new FileInputStream(excel.toFile());
             XSSFWorkbook wb = new XSSFWorkbook(fis)) {      
            XSSFSheet sheet1 = wb.getSheetAt(0);
            
				
				Cell c0 = sheet1.getRow(0).getCell(0);
				Cell c1 = sheet1.getRow(0).getCell(1);
				DataFormatter fmt = new DataFormatter();
				String data0 = fmt.formatCellValue(c0);   
				String data1 = fmt.formatCellValue(c1);


             

            driver.findElement(By.id(config.Uname())).sendKeys(data0);
            driver.findElement(By.id(config.Pword())).sendKeys(data1);
             
        }

		 
//driver.quit();
			 
		}
		
		
		
		
	
	
}
