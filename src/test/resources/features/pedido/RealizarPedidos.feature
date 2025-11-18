# language: es
Característica: Realizar Pedidos en TPido
  Como cliente registrado en TPido
  Quiero realizar pedidos de productos
  Para comprar los productos que necesito

  Antecedentes:
    Dado que cargo la página de inicio de TPido

  Esquema del escenario: Realizar pedidos con clientes registrados
    Cuando inicio sesión con el correo "<Correo>" y clave "<Clave>"
    Y cargo la página de pedidos
    Y ingreso el producto "<Producto>"
    Y ingreso la cantidad "<CantidadSolicitar>"
    Y hago clic en guardar pedido
    Entonces el sistema muestra el mensaje de confirmación "Pedido registrado correctamente"

    Ejemplos:
      | Correo                     | Clave   | Producto            | CantidadSolicitar |
      | juan.perez@gmail.com       | Pass123 | COCA COLA           | 2                 |
      | maria.gonzalez@hotmail.com | Pass456 | FRESA AMBROSOLI     | 5                 |
      | carlos.rodriguez@yahoo.com | Pass789 | INCA COLA		   | 3                 |
