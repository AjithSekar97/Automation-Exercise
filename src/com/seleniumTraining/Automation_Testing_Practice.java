package com.seleniumTraining;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;

public class Automation_Testing_Practice {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		WebElement name = driver.findElement(By.xpath("//input[@placeholder='Enter Name']"));
		name.sendKeys("Ajith");
		WebElement emailid = driver.findElement(By.xpath("//input[@placeholder='Enter EMail']"));
		emailid.sendKeys("ajith1288@gmail.com");
		WebElement phoneno = driver.findElement(By.xpath("//input[@placeholder='Enter Phone']"));
		phoneno.sendKeys("9993837373");
		WebElement address = driver.findElement(By.id("textarea"));
		address.sendKeys("dshajkdh kjdkqj");
		WebElement gender = driver.findElement(By.id("male"));
		gender.click();
		
	}
	
}
