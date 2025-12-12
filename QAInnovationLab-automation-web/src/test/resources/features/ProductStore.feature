# language: es

@testfeature
Característica: Login
  Yo como usuario
  Quiero tener una opción para iniciar sesión
  Para ver todos los ítems del Minimarket

  @test
  Escenario: Iniciar sesión exitosamente
    Dado que me encuentro en la página de login de Minimarket
    Cuando inicio sesión con usuario "dayanna@zevallos.com" y contraseña "Dayanna123#"
    Y navego a la categoria "Clothes" y subcategoria "Men"
    Y agrego 2 unidades del primer producto al carrito
    Entonces valido en el popup la confirmación del producto agregado
    Y valido en el popup que el monto total sea calculado correctamente
    Cuando finalizo la compra
    Entonces valido que el título visible de la página del carrito sea "CARRITO"


