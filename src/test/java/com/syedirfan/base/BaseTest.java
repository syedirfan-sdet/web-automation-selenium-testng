package com.syedirfan.base;
import com.syedirfan.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*; import org.openqa.selenium.firefox.*; import org.openqa.selenium.edge.*;
import org.testng.annotations.*;
import java.time.Duration;
public class BaseTest {
 protected WebDriver driver;
 @BeforeMethod public void setUp(){
  boolean headless=Boolean.parseBoolean(ConfigReader.get("headless"));
  driver=switch(ConfigReader.get("browser").toLowerCase()){
   case "firefox" -> { FirefoxOptions o=new FirefoxOptions(); if(headless)o.addArguments("-headless"); yield new FirefoxDriver(o); }
   case "edge" -> { EdgeOptions o=new EdgeOptions(); if(headless)o.addArguments("--headless=new"); yield new EdgeDriver(o); }
   default -> { ChromeOptions o=new ChromeOptions(); if(headless)o.addArguments("--headless=new"); o.addArguments("--start-maximized"); yield new ChromeDriver(o); }
  };
  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
  driver.manage().window().maximize();
  driver.get(ConfigReader.get("base.url"));
 }
 @AfterMethod public void tearDown(){ if(driver!=null) driver.quit(); }
}
