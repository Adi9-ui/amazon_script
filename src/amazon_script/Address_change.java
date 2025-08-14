package amazon_script;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
//import org.openqa.selenium.interactions.Actions;

public class Address_change {

	public static void main(String[] args) {
		System.setProperty("Webdriver.chrome.driver","D:\\jars\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/ap/signin?openid.pape.max_auth_age=0&openid.return_to=https%3A%2F%2Fwww.amazon.in%2F%3Fref_%3Dnav_ya_signin&openid.identity=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.assoc_handle=inflex&openid.mode=checkid_setup&openid.claimed_id=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.ns=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0");
        driver.manage().window().maximize();
      
        driver.findElement(By.cssSelector("input[id=\"ap_email\"]")).sendKeys(Keys.ENTER);
        driver.findElement(By.cssSelector("input[id=\"ap_email\"]")).sendKeys("8999044439");
        driver.findElement(By.cssSelector("input[id=\"continue\"]")).sendKeys(Keys.ENTER);
        driver.findElement(By.cssSelector("input[id=\"ap_password\"]")).sendKeys(Keys.ENTER);
        driver.findElement(By.cssSelector("input[id=\"ap_password\"]")).sendKeys("Adi@123");
        driver.findElement(By.cssSelector("input[id=\"signInSubmit\"]")).sendKeys(Keys.ENTER);
        
        driver.findElement(By.id("nav-global-location-popover-link")).click();
        driver.findElement(By.xpath("//*[@id=\"GLUXAddressList\"]/li[2]/span/span/span/input")).click();     
	}

}
 