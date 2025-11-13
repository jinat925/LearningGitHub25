package com.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Orangehrmtest {

	
	ChromeDriver driver;
	  @Test
	  
	  public void login() {
		  
		  driver = new ChromeDriver();
		  
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  
		  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		  driver.manage().window().maximize();
		  
		  driver.findElement(By.name("username")).sendKeys("Admin");
		  
		  driver.findElement(By.name("password")).sendKeys("admin123");
		  driver.findElement(By.xpath("//button[@type=\'submit\']")).click();
				  
		  
	  }
	
//	  public void Testadmin() {
//		  
//		  driver.findElement(By.xpath("//span[text()='Admin']")).click();
//		  
//		  boolean isDisplayed() = driver.findElement(By.xpsth(""))
//		  
//		  
//		  
//		  
//	  }
}
