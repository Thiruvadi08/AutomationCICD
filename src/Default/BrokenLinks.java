package Default;



import java.io.IOException;

import java.net.HttpURLConnection;

import java.net.MalformedURLException;

import java.net.URL;

import java.util.List;



import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;



public class BrokenLinks {

    public static void main(String[] args) throws MalformedURLException, IOException {

        System.setProperty("webdriver.chrome.driver",

                "C:\\Users\\thiru\\Documents\\Drivers\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://rahulshettyacademy.com/AutomationPractice/");



        List<WebElement> links = driver.findElements(By.tagName("a"));

        SoftAssert a = new SoftAssert();



        for (WebElement link : links) {

            String url = link.getAttribute("href");



            // skip invalid or empty hrefs

            if (url == null || url.isEmpty() || url.startsWith("javascript")) {

                continue;

            }



            try {

                HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();

                conn.setRequestMethod("GET"); // safer than HEAD

                conn.setInstanceFollowRedirects(true);

                conn.connect();



                int respCode = conn.getResponseCode();

                Assert.assertFalse(respCode < 400, url + " is a broken link with code " + respCode);

               // a.assertAll();

            } catch (Exception e) {

                a.fail(url + " threw exception: " + e.getMessage());

            }


        }




        driver.quit();

    }

}