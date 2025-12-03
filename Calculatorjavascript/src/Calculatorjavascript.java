import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.edge.EdgeDriver; 
 
public class Calculatorjavascript 
{ 
public static void main(String[] args) 
{ 

System.setProperty("webdriver.edge.driver", 
            "C:\\Users\\amool\\Desktop\\Selenium\\edgedriver\\msedgedriver.exe");
// Initialize ChromeDriver 
WebDriver driver = new EdgeDriver(); 
 
 
try { 
// Open a website 
driver.get("C:\\Users\\amool\\exp11\\calc.html"); 
 
 
// Print the title of the page 
System.out.println("Title: " + driver.getTitle()); 
 
// Wait for 60 seconds 
Thread.sleep(60000); 
} catch (Exception e) { 
System.out.println("Error: " + e.getMessage()); 
} finally { 
// Close the browser 
driver.quit(); 
} 
} 
}