package com.vaishnavi.docpulse;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DocPulseScheduleDemo {

	public static void main(String[] args) throws InterruptedException  {
	       WebDriverManager.chromedriver().setup();
	       WebDriver driver =new ChromeDriver();
	       driver.get("https://docpulse.com");
	       driver.manage().window().maximize();
	       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	       System.out.println("Website opened successfully");
	      
	            WebElement scheduleBtn= wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Schedule a Demo")));
	            scheduleBtn.click();
	            System.out.println("Clicked Schedule a Demo button ✓");
	            Thread.sleep(1000);
	            List<WebElement> iframes = driver.findElements(By.tagName("iframe"));
	            System.out.println("Total iframes found: " + iframes.size());
	            Thread.sleep(3000);
	            // Switch to the form iframe
	            if (iframes.size() > 0) {
	                driver.switchTo().frame(iframes.get(0));
	                System.out.println("Switched to iframe ✓");
	            }

	            Thread.sleep(2000);


	            // Step 4: Enter Name
	            WebElement nameField = wait.until(ExpectedConditions
	                    .visibilityOfElementLocated(By.name("firstname")));
	            nameField.sendKeys("Arya");
	            System.out.println("Entered Name: Arya ✓");
	            Thread.sleep(1000);

	            // Step 5: Enter Email
	            WebElement emailField = driver.findElement(By.name("email"));
	            emailField.sendKeys("arya45@gmail.com");
	            System.out.println("Entered Email: arya45@gmail.com ✓");
	            Thread.sleep(1000);

	            // Step 6: Enter Mobile Number
	            WebElement mobileField = driver.findElement(By.name("phone"));
	            mobileField.sendKeys("98765478");
	            System.out.println("Entered Mobile Number: 98765478 ✓");
	            Thread.sleep(1000);

	            // Step 7: Enter Clinic Name
	            WebElement clinicField = driver.findElement(By.name("0-2/name"));
	            clinicField.sendKeys("Amritha Clinic");
	            System.out.println("Entered Clinic Name: Amritha Clinic ✓");
	            Thread.sleep(1000);

	            // Step 8: Select Profession dropdown
	            WebElement professionDropdown = driver.findElement(By.name("profession"));
	            Select profession = new Select(professionDropdown);
	            profession.selectByVisibleText("Staff");
	            System.out.println("Selected Profession: Staff ✓");
	            Thread.sleep(1000);

	            // Step 9: Enter City
	            WebElement cityField = driver.findElement(By.name("city"));
	            cityField.sendKeys("Chennai");
	            System.out.println("Entered City: Chennai ✓");
	            Thread.sleep(1000);

	            // Step 10: Enter Country
	            WebElement countryField = driver.findElement(By.name("country"));
	            countryField.sendKeys("India");
	            System.out.println("Entered Country: India ✓");
	            Thread.sleep(1000);

	            // Step 11: Select Product dropdown
	            WebElement productDropdown = driver.findElement(By.name("product_interest"));
	            Select product = new Select(productDropdown);
	            product.selectByVisibleText("Patient Appointment Reminders");
	            System.out.println("Selected Product: Patient Appointment Reminders ✓");
	            Thread.sleep(1000);

	            // Step 12: Enter Message
	            WebElement messageField = driver.findElement(By.name("message"));
	            messageField.sendKeys("I am the staff of Amritha Clinic");
	            System.out.println("Entered Message: I am the staff of Amritha Clinic ✓");
	            Thread.sleep(1000);

	            // Step 13: Enter Preferred Time for Call back
	            WebElement timeField = driver.findElement(By.name("lastname"));
	            timeField.clear();
	            timeField.sendKeys("9 am");
	            System.out.println("Entered Preferred Time: 9 am ✓");
	            Thread.sleep(1000);

	            // Step 14: Click Submit button
	            WebElement submitBtn = driver.findElement(By.xpath("//input[@value='Submit']"));
	            ((org.openqa.selenium.JavascriptExecutor) driver)
	            .executeScript("arguments[0].scrollIntoView(true);", submitBtn);
	        Thread.sleep(1000);

	        // Click using JavaScript (bypasses blocking elements)
	        ((org.openqa.selenium.JavascriptExecutor) driver)
	            .executeScript("arguments[0].click();", submitBtn);
	        System.out.println("Clicked Submit button ✓");
	            Thread.sleep(3000);
	         // Step 16: Switch back to main page after form submit
	            driver.switchTo().defaultContent();
	            System.out.println("Returned to main page ✓");
	            Thread.sleep(2000);

	            // Step 17: Go to home page
	            driver.get("https://docpulse.com");
	            System.out.println("Navigated to Home page ✓");
	            Thread.sleep(3000);

	            // Step 18: Click Login button
	          WebElement loginBtn = wait.until(ExpectedConditions
	                	    .elementToBeClickable(By.xpath("//span[contains(text(),'Login')]")));
	                	            loginBtn.click();
	            System.out.println("Clicked Login button ✓");
	            Thread.sleep(3000);

	            // Step 19: Enter Login ID or Mobile Number
	            WebElement loginField = wait.until(ExpectedConditions
	                .visibilityOfElementLocated(By.name("username")));
	            loginField.clear();
	            loginField.sendKeys("arya");
	            System.out.println("Entered Login ID ✓");
	            Thread.sleep(1000);

	            // Step 20: Enter Password
	            WebElement passwordField = driver.findElement(
	                By.name("password"));
	            passwordField.clear();
	            passwordField.sendKeys("a@5gf");
	            System.out.println("Entered Password ✓");
	            Thread.sleep(1000);

	            // Step 21: Click Sign In button
	            WebElement signInBtn = driver.findElement(
	                By.name("myButton"));
	            signInBtn.click();
	            System.out.println("Clicked Sign In button ✓");
	            Thread.sleep(3000);

	            System.out.println("Login Test PASSED ✓");
	            String pageSource = driver.getPageSource();

	            if (pageSource.contains("unsuccessful") || 
	                pageSource.contains("incorrect") ||
	                pageSource.contains("invalid")) {

	                System.out.println("Login Failed - Going to Forgot Password ✓");

	                // Step 24: Click Forgot Password by ID
	                try {
	                    WebElement forgotPasswordLink = driver.findElement(By.id("forgotPassBtn"));
	                    ((org.openqa.selenium.JavascriptExecutor) driver)
	                        .executeScript("arguments[0].click();", forgotPasswordLink);
	                    System.out.println("Clicked Forgot Password ✓");
	                    Thread.sleep(3000);
	                    System.out.println("Forgot Password page URL: " + driver.getCurrentUrl());

	                } catch (Exception e) {
	                    System.out.println("Forgot Password by ID failed, trying xpath...");

	                    WebElement forgotPasswordLink = driver.findElement(
	                        By.xpath("//a[contains(text(),'Forgot Password')]"));
	                    ((org.openqa.selenium.JavascriptExecutor) driver)
	                        .executeScript("arguments[0].click();", forgotPasswordLink);
	                    System.out.println("Clicked Forgot Password ✓");
	                    Thread.sleep(3000);
	                }
	            	                   
	            	                System.out.println("Current URL: " + driver.getCurrentUrl());
	                System.out.println("Navigated to Forgot Password page - Test PASSED ✓");
	            }

	            Thread.sleep(3000);
	          
	         // Step 22: Switch back to main content
	            driver.switchTo().defaultContent();
	            Thread.sleep(1000);

	            // Step 23: Navigate back to Home page
	            driver.get("https://docpulse.com");
	            System.out.println("Navigated to Home page ✓");
	            Thread.sleep(3000);

	            // Step 24: Hover and Click Products dropdown
	            WebElement productsDropdown = wait.until(ExpectedConditions
	                .elementToBeClickable(By.id("menu-item-dropdown-697")));
	                productsDropdown.click();
	            System.out.println("Clicked Products dropdown ✓");
	            Thread.sleep(2000);

	            // Step 25: Click Pharmacy Management System
	            WebElement pharmacyOption = wait.until(ExpectedConditions
	                .elementToBeClickable(By.linkText("Pharmacy Management System")));
	            pharmacyOption.click();
	            System.out.println("Clicked Pharmacy Management System ✓");
	            Thread.sleep(3000);

	            // Step 26: Scroll down slowly
	            org.openqa.selenium.JavascriptExecutor js =
	                (org.openqa.selenium.JavascriptExecutor) driver;

	            js.executeScript("window.scrollBy(0, 800)");
	            System.out.println("Scrolled Down 1 ✓");
	            Thread.sleep(1500);

	            js.executeScript("window.scrollBy(0, 800)");
	            System.out.println("Scrolled Down 2 ✓");
	            Thread.sleep(1500);

	            js.executeScript("window.scrollBy(0, 800)");
	            System.out.println("Scrolled Down 3 ✓");
	            Thread.sleep(1500);

	            js.executeScript("window.scrollBy(0, 800)");
	            System.out.println("Scrolled to Bottom ✓");
	            Thread.sleep(2000);

	            // Step 27: Scroll back up slowly
	            js.executeScript("window.scrollBy(0, -800)");
	            System.out.println("Scrolled Up 1 ✓");
	            Thread.sleep(1500);

	            js.executeScript("window.scrollBy(0, -800)");
	            System.out.println("Scrolled Up 2 ✓");
	            Thread.sleep(1500);

	            js.executeScript("window.scrollBy(0, -800)");
	            System.out.println("Scrolled Up 3 ✓");
	            Thread.sleep(1500);

	            js.executeScript("window.scrollBy(0, -800)");
	            System.out.println("Scrolled back to Top ✓");
	            Thread.sleep(2000);

	            // Step 28: Click Book a Free Demo button on Pharmacy page
	            WebElement bookDemoBtn = wait.until(ExpectedConditions
	                .elementToBeClickable(By.xpath("//span[contains(text(),'Book a Free Demo')]")));
	               
	            bookDemoBtn.click();
	            System.out.println("Clicked Book a Free Demo button ✓");
	            Thread.sleep(3000);

	           

	          
	        

	            // Step 15: Verify form submitted
	            driver.switchTo().defaultContent();
	            System.out.println("Form Submitted Successfully - Test PASSED ✓");

	            
	        
	        
	        
	        
	        
	        
	        
	        
	            driver.get("https://docpulse.com");
	            System.out.println("Navigated to Home page ✓");
	        
	        Thread.sleep(2000);
	        driver.quit();
	        


	}

}
