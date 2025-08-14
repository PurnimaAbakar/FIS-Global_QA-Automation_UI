import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class ebay {
    public static void main(String[] args) throws InterruptedException {

        //1st test - open the browser
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        //2nd test -Navigate to ebay.com
        driver.get("https://www.ebay.com/");
        driver.manage().window().maximize();

        //3rd test -Search for ‘book’
        WebElement searchBox = driver.findElement(By.id("gh-ac"));
        searchBox.sendKeys("book" + Keys.ENTER);

        //handling Find Similar Items Window
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        try {
            WebElement findSimilarItemsWindow = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label='Close Tourtip']")));
            if (findSimilarItemsWindow.isDisplayed()) {
                findSimilarItemsWindow.click();
            }
            System.out.println("Closed 'Find similar items' popup.");
        } catch (TimeoutException e) {
            System.out.println("Popup did not appear.");
        }

        //4th test -Click on the first book in the list
        WebElement firstBook = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//li[contains(@class,'s-card')]//a[@class='image-treatment'])[1]")
        ));
        firstBook.click();

        //Switching to new tab
        Set<String> windowHandles = driver.getWindowHandles();
        List<String> handlesList = new ArrayList<>(windowHandles);
        driver.switchTo().window(handlesList.get(1));
        System.out.println("Title of new tab: " + driver.getTitle());

        //5th test -In the item listing page, click on ‘Add to cart’
        WebElement addToCartButton = driver.findElement(By.xpath("//span[text()='Add to cart']"));
        addToCartButton.click();

        //Add to cart dialog window close button
        WebElement closeButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label='Close overlay']")));
        closeButton.click();

        //6th test -verify the cart has been updated and displays the number of items in the cart as shown below in yellow.

        WebElement cartCount = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='gh-cart__icon']")));
        wait.until(driver1 -> !cartCount.getText().trim().isEmpty());

        String countText = cartCount.getText().trim();
        Assert.assertEquals(countText, "1", "Cart count did not update correctly!");
        System.out.println("Cart updated " + countText + " item.");

        driver.quit();

    }
}


