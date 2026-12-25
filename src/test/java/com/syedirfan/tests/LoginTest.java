package com.syedirfan.tests;
import com.syedirfan.base.BaseTest;
import com.syedirfan.pages.*;
import com.syedirfan.utils.ConfigReader;
import org.testng.Assert; import org.testng.annotations.Test;
public class LoginTest extends BaseTest {
 @Test(groups="smoke") public void validLoginReachesDashboard(){
  new LoginPage(driver).loginAs(ConfigReader.get("username"),ConfigReader.get("password"));
  Assert.assertTrue(new DashboardPage(driver).isDisplayed());
 }
 @Test public void invalidPasswordShowsError(){
  LoginPage p=new LoginPage(driver); p.loginAs("Admin","wrong-password");
  Assert.assertTrue(p.errorText().contains("Invalid credentials"));
 }
 @Test public void emptyCredentialsShowRequired(){
  LoginPage p=new LoginPage(driver); p.loginAs("","");
  Assert.assertTrue(p.requiredShown());
 }
 @Test public void logoutReturnsToLogin(){
  new LoginPage(driver).loginAs(ConfigReader.get("username"),ConfigReader.get("password"));
  DashboardPage d=new DashboardPage(driver); Assert.assertTrue(d.isDisplayed()); d.logout();
  Assert.assertTrue(driver.getCurrentUrl().contains("auth/login"));
 }
}
