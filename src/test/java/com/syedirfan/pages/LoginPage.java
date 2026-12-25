package com.syedirfan.pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
public class LoginPage {
 private final WebDriver driver; private final WebDriverWait wait;
 private final By username=By.name("username"), password=By.name("password"),
  loginBtn=By.cssSelector("button[type='submit']"), error=By.cssSelector(".oxd-alert-content-text"),
  required=By.cssSelector(".oxd-input-field-error-message");
 public LoginPage(WebDriver d){driver=d;wait=new WebDriverWait(d,Duration.ofSeconds(10));}
 public void loginAs(String u,String p){
  wait.until(ExpectedConditions.visibilityOfElementLocated(username)).sendKeys(u);
  driver.findElement(password).sendKeys(p); driver.findElement(loginBtn).click();
 }
 public String errorText(){ return wait.until(ExpectedConditions.visibilityOfElementLocated(error)).getText(); }
 public boolean requiredShown(){ return wait.until(ExpectedConditions.visibilityOfElementLocated(required)).isDisplayed(); }
}
