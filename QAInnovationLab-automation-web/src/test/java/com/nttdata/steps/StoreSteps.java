package com.nttdata.steps;

import com.nttdata.page.StoreHomePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class StoreSteps {

    private WebDriver driver;
    private WebDriverWait wait;

    public StoreSteps(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void goToCategory(String category) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(StoreHomePage.clothesCategory));
        driver.findElement(StoreHomePage.clothesCategory).click();
    }

    public void goToSubCategory(String subcategory) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(StoreHomePage.menSubCategory));
        driver.findElement(StoreHomePage.menSubCategory).click();
    }
}
