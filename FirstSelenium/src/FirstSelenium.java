import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.edge.EdgeDriver; 
 
public class FirstSelenium { 
public static void main(String[] args) { 
// Set the path to the ChromeDriver executable 
System.setProperty("webdriver.chrome.driver",  
"C:\\Users\\amool\\Desktop\\Selenium\\edgedriver\\msedgedriver.exe"); 
// Initialize ChromeDriver 
WebDriver driver = new EdgeDriver(); 
 
 
try { 
// Open a website 
driver.get("https://www.google.com"); 
 
// Print the title of the page 
System.out.println("Title: " + driver.getTitle()); 
 
// Wait for 60 seconds 
Thread.sleep(60000); 
} catch (InterruptedException e) { 
System.out.println("Error: " + e.getMessage()); 
} finally { 
// Close the browser 
driver.quit(); 
} 
} 
}