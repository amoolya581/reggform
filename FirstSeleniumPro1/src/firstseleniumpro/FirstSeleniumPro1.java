package firstseleniumpro;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class FirstSeleniumPro1 {
    public static void main(String[] args) {
        // ✅ Set the path to the Edge WebDriver executable
        System.setProperty("webdriver.edge.driver", 
            "C:\\Users\\amool\\Desktop\\Selenium\\edgedriver\\msedgedriver.exe");

        // ✅ Initialize EdgeDriver
        WebDriver driver = new EdgeDriver();

        try {
            // ✅ Open a local HTML file
            driver.get("C:\\Users\\amool\\Desktop\\damoolya581\\index.html");

            // ✅ Print the title of the page
            System.out.println("Title: " + driver.getTitle());

            // Wait for 5 seconds to view the page (optional)
            Thread.sleep(5000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            // ✅ Close the browser
            driver.quit();
        }
    }
}