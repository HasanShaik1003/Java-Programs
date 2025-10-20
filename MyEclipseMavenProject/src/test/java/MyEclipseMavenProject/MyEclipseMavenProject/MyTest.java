package MyEclipseMavenProject.MyEclipseMavenProject;

import java.io.File;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.io.FileHandler;

public class MyTest {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		WebElement element = driver.findElement(By.xpath("xpath"));
		Select s = new Select(element);
		s.deselectAll();
		List<WebElement> slectelements = s.getAllSelectedOptions();
		
		JavascriptExecutor js = (JavascriptExecutor) driver ;
		js.executeScript("argument[0].scrollIntoView();", element); //scroll 
		js.executeScript("argument[0].click();", element); //click
		js.executeScript("argument[0].style.border='3px solid red';", element);// highlight 
		js.executeScript("return document.title;", element); // get the the title
		js.executeScript("history.go(0)"); // refresh
		
		//waits
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Explicit Wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("xpath")));
		
		
		//Screenshot
		TakesScreenshot screenshot = (TakesScreenshot)driver;
		File srcFile = screenshot.getScreenshotAs(OutputType.FILE);
		File targetFile = new File("screenshot.png");
		FileUtils.copyFile(srcFile,targetFile);
		
		
		// Cast WebDriver to TakesScreenshot
        TakesScreenshot ts = (TakesScreenshot) driver;

        // Get the screenshot as a File object
        File sourceFile = ts.getScreenshotAs(OutputType.FILE);

        // Define the destination for the screenshot
        File destinationFile = new File("./screenshots/full_page_screenshot.png");

        // Copy the screenshot to the destination
        // Using FileUtils (Apache Commons IO)
        FileUtils.copyFile(sourceFile, destinationFile);
		
		
		
		
//		driver.close();
		}

}
