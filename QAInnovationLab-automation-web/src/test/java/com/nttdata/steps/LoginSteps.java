package com.nttdata.steps;

import com.nttdata.page.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginSteps {

    private WebDriver driver;
    private WebDriverWait wait;

    public LoginSteps(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void clickLoginIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(LoginPage.loginIcon));
        driver.findElement(LoginPage.loginIcon).click();
    }

    public void enterUser(String user) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(LoginPage.userInput));
        driver.findElement(LoginPage.userInput).sendKeys(user);
    }

    public void enterPassword(String pass) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(LoginPage.passInput));
        driver.findElement(LoginPage.passInput).sendKeys(pass);
    }

    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(LoginPage.loginButton));
        driver.findElement(LoginPage.loginButton).click();
    }
}
