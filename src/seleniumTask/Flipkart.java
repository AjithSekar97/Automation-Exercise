package seleniumTask;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://automationexercise.com/");
		driver.manage().window().maximize(); 
		JavascriptExecutor js = (JavascriptExecutor) driver;
		/*WebElement product =driver.findElement(By.xpath("//a[text()=' Products']"));
		product.click();
		WebElement search =driver.findElement(By.xpath("//input[@placeholder='Search Product']"));
		search.sendKeys("Tshirt");
		WebElement searchbutton = driver.findElement(By.xpath("//button[@type='button']"));
		js.executeScript("arguments[0].click();", searchbutton);
		//searchbutton.click();
		WebElement viewproduct =driver.findElement(By.xpath("(//div[@class='choose']//ul//a[text()='View Product'])[1]"));
		js.executeScript("arguments[0].click();", viewproduct);
		//viewproduct.click();
		WebElement addtocart =driver.findElement(By.xpath("//button[@type='button']"));
		js.executeScript("arguments[0].click();", addtocart);
		Thread.sleep(4000);		
		//addtocart.click();
		WebElement viewcart =driver.findElement(By.xpath("//u[text() ='View Cart']"));
		js.executeScript("arguments[0].click();", viewcart);
		//viewcart.click();
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());*/
		
		WebElement signup = driver.findElement(By.xpath("//a[text()=' Signup / Login']"));
		signup.click();
		WebElement signupname =driver.findElement(By.xpath("//input[@placeholder='Name']"));
		signupname.sendKeys("Ajith");
		WebElement signupemail = driver.findElement(By.xpath("//form[@action='/signup']//input[@name='email']"));
		signupemail.sendKeys("ajithrs543@gmail.com");
		WebElement clicksignup = driver.findElement(By.xpath("//form[@action='/signup']//button[@type='submit']"));
		clicksignup.click();
		//Thread.sleep(4000);
		WebElement radiobuttonMr = driver.findElement(By.cssSelector("#id_gender1"));
		if(!radiobuttonMr.isSelected());
		radiobuttonMr.click();
		WebElement password = driver.findElement(By.xpath("//input[@type='password']"));
		password.sendKeys("qwerty@123");
		WebElement day = driver.findElement(By.xpath("//select[@name='days']"));
		js.executeScript("arguments[0].click();", day);

		//day.click();
		Thread.sleep(4000);
		WebElement month = driver.findElement(By.xpath("//select[@name='months']"));
		js.executeScript("arguments[0].click();", month);

		//month.click();
		Thread.sleep(4000);
		WebElement year = driver.findElement(By.xpath("//select[@name='years']"));
		js.executeScript("arguments[0].click();", year);

		//year.click();
		Thread.sleep(4000);
		WebElement checkbox1 = driver.findElement(By.cssSelector("#newsletter"));
		if(!checkbox1.isSelected()) {
		checkbox1.click();
		}
		WebElement checkbox2 = driver.findElement(By.cssSelector("#optin"));
		if(!checkbox2.isSelected()) {
			checkbox2.click();
		}
		WebElement firstname = driver.findElement(By.xpath("//input[@id='first_name']"));
		firstname.sendKeys("Ajith");
		WebElement lastname = driver.findElement(By.xpath("//input[@id='last_name']"));
		lastname.sendKeys("R S");
		WebElement address1 = driver.findElement(By.xpath("//input[@id='address1']"));
		address1.sendKeys("Perungudi, Chennai");
		//WebElement country = driver.findElement(By.xpath("//select[@name='country']"));
		//country.click();
		WebElement state = driver.findElement(By.xpath("//input[@id='state']"));
		state.sendKeys("TamilNadu");
		WebElement city = driver.findElement(By.xpath("//input[@id='city']"));
		city.sendKeys("Chennai");
		WebElement zipcode = driver.findElement(By.xpath("//input[@id='zipcode']"));
		zipcode.sendKeys("600096");
		WebElement mobilenumber = driver.findElement(By.xpath("//input[@id='mobile_number']"));
		mobilenumber.sendKeys("9965173172");
		WebElement createaccount = driver.findElement(By.xpath("//form//button[@data-qa='create-account']"));
		createaccount.click();
	} 
}
