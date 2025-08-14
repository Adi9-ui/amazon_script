package amazon_script;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon_fresh { 

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
         
        driver.get("https://www.amazon.in/ap/signin?openid.pape.max_auth_age=0&openid.return_to=https%3A%2F%2Fwww.amazon.in%2F%3F%26tag%3Dgooghydrabk1-21%26ref%3Dnav_signin%26adgrpid%3D155259813593%26hvpone%3D%26hvptwo%3D%26hvadid%3D713930225169%26hvpos%3D%26hvnetw%3Dg%26hvrand%3D16293117933273175159%26hvqmt%3De%26hvdev%3Dc%26hvdvcmdl%3D%26hvlocint%3D%26hvlocphy%3D9301240%26hvtargid%3Dkwd-64107830%26hydadcr%3D14452_2402225%26gad_source%3D1&openid.identity=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.assoc_handle=inflex&openid.mode=checkid_setup&openid.claimed_id=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.ns=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0");
        driver.manage().window().maximize();
        driver.findElement(By.cssSelector("input[id=\"ap_email\"]")).sendKeys("8999044439");       
        driver.findElement(By.cssSelector("input[id=\"continue\"]")).click();
        
        driver.findElement(By.cssSelector("input[id=\\\"ap_password\\\"]"+ "")).sendKeys("Adi@123");
        driver.findElement(By.cssSelector("input[id=\"signInSubmit\"]")).click();
        
        driver.findElement(By.cssSelector("input[placeholder=\"Search Amazon.in\"]")).sendKeys(Keys.ENTER);
        driver.findElement(By.cssSelector("input[placeholder=\"Search Amazon.in\"]")).sendKeys("Amazon fresh");
        driver.findElement(By.cssSelector("input[type=\"submit\"]")).click();
        driver.findElement(By.id("a-autoid-0-announce")).click();
     
         Thread.sleep(4000);
         

    }

}