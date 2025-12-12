package com.nttdata.stepsdefinitions;

import com.nttdata.page.LoginPage;
import com.nttdata.steps.LoginSteps;
import com.nttdata.steps.ProductSteps;
import com.nttdata.steps.StoreSteps;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

import static com.nttdata.core.DriverManager.getDriver;
import static com.nttdata.core.DriverManager.screenShot;

public class LoginStepsDef {

    private WebDriver driver;
    private LoginSteps loginSteps;
    private StoreSteps storeSteps;
    private ProductSteps productSteps;

    @Dado("que me encuentro en la página de login de Minimarket")
    public void queMeEncuentroEnLaPaginaDeLoginDeMinimarket() {

        driver = getDriver();
        driver.get("https://qalab.bensg.com/store/pe/");


        loginSteps = new LoginSteps(driver);
        storeSteps = new StoreSteps(driver);
        productSteps = new ProductSteps(driver);


        screenShot();
    }

    @Cuando("inicio sesión con usuario {string} y contraseña {string}")
    public void inicioSesionConUsuarioYContraseña(String user, String pass) {

        loginSteps.clickLoginIcon();
        loginSteps.enterUser(user);
        loginSteps.enterPassword(pass);
        loginSteps.clickLoginButton();

        screenShot();
    }

    @Cuando("navego a la categoria {string} y subcategoria {string}")
    public void navegoCategoriaSubcategoria(String category, String subcategory) {
        storeSteps.goToCategory(category);
        storeSteps.goToSubCategory(subcategory);
        screenShot();
    }

    @Y("agrego {int} unidades del primer producto al carrito")
    public void agregoUnidadesPrimerProducto(int cantidad) {
        productSteps.addFirstProductToCart(cantidad);
        screenShot();
    }

    @Entonces("valido en el popup la confirmación del producto agregado")
    public void validoPopupConfirmacion() {

        // Obtener el mensaje y eliminar posibles caracteres invisibles al inicio o final
        String mensaje = productSteps.getPopupMessage().trim().toLowerCase();

        // Validación correcta en español
        Assertions.assertTrue(
                mensaje.contains("producto añadido") || mensaje.contains("agregado"),
                "El mensaje mostrado en el popup no es el esperado: " + mensaje
        );


        screenShot();
    }

    @Entonces("valido en el popup que el monto total sea calculado correctamente")
    public void validoPopupMontoTotal() {
        int cantidad = 2; // la cantidad que agregaste al carrito
        double precioUnitario = productSteps.getProductPrice();
        double totalEsperado = precioUnitario * cantidad;

        double totalPopup = productSteps.getPopupTotal();

        Assertions.assertEquals(totalEsperado, totalPopup, 0.01,
                "El total mostrado en el popup no coincide con el cálculo esperado");
    }

    @Cuando("finalizo la compra")
    public void finalizoLaCompra() {
        productSteps.confirmPurchase();

    }

    @Entonces("valido que el título visible de la página del carrito sea {string}")
    public void validoTituloVisibleCarrito(String tituloEsperado) {
        String tituloActual = productSteps.getCarritoTitulo();
        Assertions.assertEquals(tituloEsperado, tituloActual,
                "El título visible de la página del carrito no coincide con el esperado");
        screenShot();
    }


}