# language: es
Característica: Registrar Clientes en TPido
  Como usuario del sistema TPido
  Quiero registrar nuevos clientes
  Para que puedan acceder al sistema

  Antecedentes:
    Dado que cargo la página de inicio de TPido

  Esquema del escenario: Registrar clientes con diferentes datos
    Cuando hago clic en registrar nuevo usuario
    Y ingreso el nombre "<Nombre>"
    Y ingreso el apellido "<Apellido>"
    Y ingreso el correo "<Correo>"
    Y ingreso la clave "<Clave>"
    Y hago clic en el botón guardar
    Entonces el sistema muestra el mensaje "<MensajeRespuesta>"

    Ejemplos:
      | Nombre  | Apellido  | Correo                    | Clave      | MensajeRespuesta                    |
      | Juan    | Pérez     | juan.perez@gmail.com      | Pass123    | Usuario registrado correctamente    |
      | María   | González  | maria.gonzalez@hotmail.com| Pass456    | Usuario registrado correctamente    |
      | Carlos  | Rodríguez | carlos.rodriguez@yahoo.com| Pass789    | Usuario registrado correctamente    |
      | Pedro   | López     | correoInvalido            | Pass111    | Correo electrónico no válido        |
      | Ana     | Martínez  | juan.perez@gmail.com      | Pass222    | El correo electrónico ya existe     |
