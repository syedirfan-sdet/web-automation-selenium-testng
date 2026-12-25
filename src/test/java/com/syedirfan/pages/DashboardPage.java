package com.syedirfan.pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
public class DashboardPage {
 private final WebDriver driver; private final WebDriverWait wait;
 private final By header=By.cssSelector(".oxd-topbar-header-breadcrumb h6"),
  userMenu=By.cssSelector(".oxd-userdropdown-tab"), logout=By.linkText("Logout");
 public DashboardPage(WebDriver d){driver=d;wait=new WebDriverWait(d,Duration.ofSeconds(10));}
 public boolean isDisplayed(){ return wait.until(ExpectedConditions.visibilityOfElementLocated(header)).getText().equals("Dashboard"); }
 public void logout(){ driver.findElement(userMenu).click(); wait.until(ExpectedConditions.elementToBeClickable(logout)).click(); }
}
