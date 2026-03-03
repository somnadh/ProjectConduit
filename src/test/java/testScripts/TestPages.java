package testScripts;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import base.TestBase;
import pages.Article;
import pages.LoginPage;

public class TestPages {
	WebDriver driver;
	LoginPage login;
	Article newArt;
	
  @Test
  public void setUp() {
	  TestBase.initDriver();
	  driver=TestBase.getDriver();
	  TestBase.OpenUrl("https://conduit-realworld-example-app.fly.dev/#/login");
	  login=new LoginPage(driver);
	  newArt=new Article(driver);
  }
  
  @Test(priority=1)
  public void validLoignTest() {
	  login.loginIntoApp("somu@gmail.com", "Learn@2026");
	  
  }
  
  @Test(priority=2)
  public void publishArticleTest() {
	  Assert.assertTrue(newArt.isUserLoggedin());
	  newArt.publishArticle("Somu1784787", "My First Article", "Testing purpose", "#somu");
	  
	  
  }
  
  @Test(priority=3)
  public void editArticleTest() {
	  newArt.publishArticle("Somu143", "My First Article edit", "Testing purpose edit", "#somu");
	  Assert.assertTrue(newArt.isArticlePublished());
  }
  
  @Test(priority=4)
  public void deleteArticleTest() {
	  newArt.deleteArticle();
	  
  }
  
  @AfterTest
  public void closeApp() {
	  TestBase.tearDown();
  }
  
}
