package testRunner;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class Flipkarttest {
 


	 @Test

	    public void runOnSauceLabs() throws Exception {

		 String SauceUserName = "oauth-komalsaibavisetti-cfc67";
		 String SauceAccessKey = "762ca71e-2733-4a0b-af0c-de0c57abdd87";

	        // Sauce Labs URL

	        String sauceURL = "https://" + SauceUserName + ":" + SauceAccessKey +

	                  "@ondemand.eu-central-1.saucelabs.com/wd/hub";
 
	        // Desired capabilities

	        DesiredCapabilities caps = new DesiredCapabilities();

	        caps.setCapability("browserName", "chrome");

	        caps.setCapability("platformName", "macOS 13");

	        caps.setCapability("browserVersion", "latest");
 
	        // Sauce-specific options

	        caps.setCapability("sauce:options", new java.util.HashMap<String, Object>() {{

	            put("name", "Filpkart Test");

	            put("build", "Build-102");

	        }});
 
	        // Start remote driver

	        WebDriver driver = new RemoteWebDriver(new URL(sauceURL), caps);
 
	        driver.get("https://www.flipkart.com/");

	        driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[1]/div/div/div/div/div/div/div/div/div/div[1]/div/div/header/div[1]/div[2]/form/div/div/input")).sendKeys("mobiles");	        

	        System.out.println("Title: " + driver.getTitle());
 
	        driver.quit();

	    }

}
 