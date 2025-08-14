package amazon_script;

import org.openqa.selenium.*;

import org.openqa.selenium.chrome.*;

public class Multiple_search {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("Webdriver.chrome.driver","D:\\jars\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
        driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=713930225169&hvpos=&hvnetw=g&hvrand=10352041356645418399&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9154203&hvtargid=kwd-64107830&hydadcr=14452_2402225&gad_source=1");
        driver.manage().window().maximize();
        
        
        driver.findElement(By.id("twotabsearchtextbox")).click();
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone 15");
        driver.findElement(By.cssSelector("input[type=\"submit\"]")).sendKeys(Keys.ENTER);
        driver.findElement(By.id("twotabsearchtextbox")).clear();
        
        driver.findElement(By.id("twotabsearchtextbox")).click();
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iwatch");
        driver.findElement(By.cssSelector("input[type=\"submit\"]")).sendKeys(Keys.ENTER);
        driver.findElement(By.id("twotabsearchtextbox")).clear();
        
        driver.findElement(By.id("twotabsearchtextbox")).click();
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Axor helmet");
        driver.findElement(By.cssSelector("input[type=\"submit\"]")).sendKeys(Keys.ENTER);
        driver.findElement(By.id("twotabsearchtextbox")).clear();
        
        driver.findElement(By.id("twotabsearchtextbox")).click();
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Balaklava");
        driver.findElement(By.cssSelector("input[type=\"submit\"]")).sendKeys(Keys.ENTER);
        driver.findElement(By.id("twotabsearchtextbox")).clear();
        
        Thread.sleep(4000);
        driver.quit();
       
       
	}

}
