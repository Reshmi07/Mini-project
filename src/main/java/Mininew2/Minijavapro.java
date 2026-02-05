package Mininew2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;


import java.time.Duration;

public class Minijavapro {

    WebDriver driver;
    WebDriverWait wait;

    
    @Parameters("browser")
    @BeforeTest
    public void setup(String browser) {

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        }
        else  {
            driver = new FirefoxDriver();
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get("https://www.ebay.com/");
    }

    
    // Verify homepage title
    @Test(priority = 0)
    public void test1() {

        String title = driver.getTitle();

        if (title.contains("eBay")) {
            System.out.println("PASS: Homepage title verified → " + title);
        } else {
            System.out.println("FAIL: Homepage title incorrect → " + title);
        }

        Assert.assertTrue(title.contains("eBay"),
                "Homepage title verification failed");
    }
    

    
    // Search for product
    @Test(priority = 1)
    public void test2() {

        WebElement searchBox = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("gh-ac")) );
        searchBox.clear();
        searchBox.sendKeys("wireless mouse");

        driver.findElement(By.id("gh-search-btn")).click();

        
    }

    // Filter by category
    @Test(priority = 2)
    public void test3() {
   	 WebElement sh= wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[text()='Computer wireless mouse USB 2.4Ghz optical for PC laptop']") )  );

        sh.click();
        for (String win : driver.getWindowHandles()) {
           driver.switchTo().window(win);
     
       
   }
       
   }


   
    //select color
    @Test(priority = 3)
    

    	public void test4() {
    	
    	
    	Actions act = new Actions(driver);
    	WebElement selectButton = wait.until(
 	            ExpectedConditions.elementToBeClickable(
 	                    By.xpath("//button[contains(@value,'Select')]")  ) );
    	
    	   
    	act.moveToElement(selectButton).click().perform();

        // Move to Gold and click
        WebElement gold = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[normalize-space()='Gold']")));
        act.moveToElement(gold).click().perform();

        System.out.println("PASS: Gold color selected");
    }
    
    @Test(priority = 4)
    public void test5() {

    	
        	

            
    	 WebElement addToCart = wait.until(
                 ExpectedConditions.elementToBeClickable(
                         By.xpath("//a[contains(@id,'atcBtn') or contains(@id,'binBtn')]")  ) );

         addToCart.click();
         System.out.println("PASS: Add to cart / Buy It Now clicked");
         
         
    	
         
     }
}

    		