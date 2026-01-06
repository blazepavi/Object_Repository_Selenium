package obj.Utility;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class ConfigFileReader {
	
	Properties pro;
	
	public ConfigFileReader() {
		
		
		try {
			
			
			File src = new File("./PropertiesFile/config.property");
			FileInputStream fis = new FileInputStream(src);
			pro = new Properties();
			pro.load(fis);
			
			
		}catch(Exception e){
			
			System.out.println("Exception is..." + e.getMessage());
			
			
		}
		
		
	}
	
//	public String getFireFoxPath() {
//		String path = pro.getProperty("FireFoxDriver");
//		return path;
//	}
//
//	public String getChromePath() {
//		String path = pro.getProperty("ChromeDriver");
//		return path;
//	}

	public String getExcelPath() {
		String sheetPath = pro.getProperty("ExcelPath");
		return sheetPath;
				
	}
	
	public String getEdgePath() {
		String path = pro.getProperty("EdgeDriver");
		return path;
	}
	
	
	public String getAppUrl() {
		String baseurl = pro.getProperty("baseUrl");
		return baseurl;
	}
	public String Uname() {
		String username = pro.getProperty("Uname");
		return username;
	}
	public String Pword() {
		String pword = pro.getProperty("psd");
		return pword;
	}
	public String SignInButton() {
		String signin = pro.getProperty("SignIn");
		return signin;
	}

}
