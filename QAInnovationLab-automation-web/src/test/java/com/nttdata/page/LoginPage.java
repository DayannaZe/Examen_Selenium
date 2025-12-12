package com.nttdata.page;

import org.openqa.selenium.By;

public class LoginPage {


    public static By loginIcon = By.xpath("//*[@id=\"_desktop_user_info\"]/div/a");

    public static By userInput = By.id("field-email");
    public static By passInput = By.id("field-password");
    public static By loginButton = By.id("submit-login");

    public static By items = By.cssSelector(".product-miniature");
}
