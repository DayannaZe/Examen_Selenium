package com.nttdata.steps;

import com.nttdata.page.ProductPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.text.NumberFormat;
import java.text.ParseException;
import java.time.Duration;
import java.util.List;
import java.util.Locale;

public class ProductSteps {

    private WebDriver driver;
    private WebDriverWait wait;

    public ProductSteps(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void addFirstProductToCart(int cantidad) {
        List<WebElement> products = driver.findElements(ProductPage.productList);
        if (products.isEmpty()) {
            throw new RuntimeException("No se encontraron productos en la lista");
        }

        products.get(0).click();


        for (int i = 1; i < cantidad; i++) {
            wait.until(ExpectedConditions.elementToBeClickable(ProductPage.addQuantityButton)).click();
        }


        wait.until(ExpectedConditions.elementToBeClickable(ProductPage.addToCartButton)).click();
    }


    public String getPopupMessage() {
        WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(ProductPage.successMessage));
        return popup.getText().trim();
    }


    public double getProductPrice() {
        WebElement priceElement = wait.until(ExpectedConditions.visibilityOfElementLocated(ProductPage.productPrice));
        String priceText = priceElement.getText();
        return parsePrice(priceText);
    }


    public double getPopupTotal() {
        WebElement totalElement = wait.until(ExpectedConditions.visibilityOfElementLocated(ProductPage.popupTotal));
        String totalText = totalElement.getText();
        return parsePrice(totalText);
    }


    private double parsePrice(String priceText) {
        try {
            NumberFormat format = NumberFormat.getInstance(Locale.GERMANY);
            Number number = format.parse(priceText.replaceAll("[^0-9,\\.]", ""));
            return number.doubleValue();
        } catch (ParseException e) {
            throw new RuntimeException("No se pudo parsear el precio: " + priceText, e);
        }
    }

    public void confirmPurchase() {
        WebElement confirmBtn = wait.until(ExpectedConditions.elementToBeClickable(ProductPage.orderConfirmation));
        confirmBtn.click();
    }

    public String getCarritoTitulo() {
        return driver.findElement(ProductPage.carritoTitulo).getText().trim();
    }







}

