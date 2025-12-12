package com.nttdata.page;

import org.openqa.selenium.By;

public class ProductPage {


    public static By productList = By.cssSelector("#js-product-list .product-miniature");

    public static By addQuantityButton = By.cssSelector("button.bootstrap-touchspin-up");

    public static By addToCartButton = By.cssSelector("button.add-to-cart");

    public static By continueButton = By.cssSelector(".continue.btn.btn-primary");

    public static By successMessage = By.id("myModalLabel");

    public static By productPrice = By.cssSelector("#blockcart-modal .product-price");

    public static By popupTotal = By.cssSelector("#blockcart-modal .product-total .value");

    public static By orderConfirmation = By.cssSelector("#blockcart-modal a.btn-primary");

    public static By carritoTitulo = By.cssSelector(".card-block > h1");

    public static By productPrices = By.cssSelector(".product-line-info .current-price span");

    public static By productQuantities = By.cssSelector("#cart-subtotal-products > span.label.js-subtotal");


    public static By totalCarrito = By.cssSelector(".cart-summary-line.cart-total");


}
