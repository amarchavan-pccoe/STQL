package com.example.STQA;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.Scanner;

public class SeleniumTest {
    public static void main(String[] args) {
        // 1. Setup ChromeDriver for Ubuntu
        WebDriverManager.chromedriver().setup();

        // 2. Options for Linux (Ubuntu) environment
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");

        WebDriver driver = new ChromeDriver(options);

        try {
            // 3. Navigate to your local Spring Boot app
            driver.get("http://localhost:8080/index.html");
            System.out.println("Page opened...");

            // 4. Automation logic
            driver.findElement(By.id("nameInput")).sendKeys("Amar Chavan");

            // Short pause to see the typing action
            Thread.sleep(1000);

            driver.findElement(By.id("submitBtn")).click();
            System.out.println("Submit button clicked.");

            // 5. WAIT: Give the backend time to respond and the page to load
            Thread.sleep(3000);

            // 6. VERIFICATION: Capture the text from the response page
            String resultText = driver.findElement(By.tagName("body")).getText();
            System.out.println("Backend Response Received: " + resultText);

            if(resultText.contains("Hello, Amar Chavan")) {
                System.out.println("TEST STATUS: PASSED");
            } else {
                System.out.println("TEST STATUS: FAILED");
            }

            // 7. OPTIONAL: Hard Stop (Wait for user to press Enter in IntelliJ before closing)
            System.out.println("--------------------------------------------------");
            System.out.println("Press ENTER in the console to close the browser...");
            Scanner scanner = new Scanner(System.in);
            scanner.nextLine();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 8. Close the browser
            driver.quit();
            System.out.println("Browser closed. Test Complete.");
        }
    }
}