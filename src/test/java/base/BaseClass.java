package base;
 

	import java.io.File;
	import java.io.FileReader;
	import java.io.IOException;
	import java.text.SimpleDateFormat;
	import java.time.Duration;
	import java.util.Date;
	import java.util.Properties;
	import org.apache.commons.io.FileUtils;
	import org.openqa.selenium.OutputType;
	import org.openqa.selenium.TakesScreenshot;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	public class BaseClass {
	    public static WebDriver driver;
	    public static Properties prop = new Properties();
	    static {
	        try {
	            String configPath = "C:\\\\Users\\\\nikud\\\\eclipse-workspace\\\\pepper4\\\\config.properties";
	            FileReader fr = new FileReader(configPath);
	            prop.load(fr);
	            fr.close();
	        } catch (IOException e) {
	            System.err.println("Config load error: " + e.getMessage());
	        }
	    }
	    // Launch browser
	    public void launchBrowser() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        String url = prop.getProperty("url");
	        driver.get(url);
	    }
	    // Quit driver
	    public void quitDriver() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	    // Screenshot
	    public String captureScreen(String testName) throws IOException {
	        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
	        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	        String targetPath = System.getProperty("user.dir") + "\\Screenshots\\" + testName + "_" + timeStamp + ".png";
	        File dest = new File(targetPath);
	        FileUtils.copyFile(src, dest);
	        return targetPath;
	    }
	}
 
 