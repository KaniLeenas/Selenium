package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class HelloSelenium {
	
public static void main(String[] args) {
	
	WebDriver driver = new EdgeDriver();
	driver.get("https://mvnrepository.com");
	driver.quit();
	
}

}
