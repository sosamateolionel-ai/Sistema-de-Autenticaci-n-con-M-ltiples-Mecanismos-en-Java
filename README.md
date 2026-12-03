# Sistema de Autenticación con Múltiples Mecanismos en Java

## Descripción

Este proyecto implementa un sistema de autenticación que permite validar la identidad de los usuarios mediante diferentes mecanismos, utilizando **interfaces y polimorfismo**.

Se desarrollan tres métodos de autenticación:

- **Contraseña tradicional:** verifica las credenciales almacenadas para cada usuario.
- **Autenticación biométrica:** simula la validación mediante tokens biométricos.
- **OAuth 2.0:** simula la autenticación mediante tokens de acceso de un proveedor externo.

El sistema utiliza una interfaz común llamada `MecanismoAutenticacion`, que permite intercambiar los mecanismos de autenticación sin modificar la lógica principal del controlador.

## Funcionamiento del programa

El programa realiza las siguientes operaciones:

1. Crea los mecanismos de autenticación disponibles.
2. Inicializa el controlador utilizando la autenticación por contraseña.
3. Prueba un inicio de sesión con credenciales correctas y otro con credenciales incorrectas.
4. Cambia al mecanismo biométrico y realiza dos intentos de acceso.
5. Cambia al mecanismo OAuth 2.0 y realiza otros dos intentos.
6. El controlador verifica cada identidad mediante el mecanismo seleccionado.
7. Finalmente, muestra en consola si el acceso fue permitido o denegado.

## Clases e interfaz principales

| Componente | Responsabilidad |
|---|---|
| `MecanismoAutenticacion` | Define el contrato común para todos los mecanismos de autenticación. |
| `AuthPasswordTradicional` | Administra y verifica credenciales de usuario y contraseña. |
| `AuthBiometrica` | Simula la validación de identidad mediante tokens biométricos. |
| `AuthOAuthProveedor` | Simula la autenticación mediante tokens de acceso de un proveedor externo. |
| `ControladorAcceso` | Administra el mecanismo actual y procesa los intentos de inicio de sesión. |
| `Main` | Crea los mecanismos, ejecuta las pruebas y muestra los resultados. |

## Resultados esperados

El programa realiza seis intentos de autenticación:

| Mecanismo | Intentos | Permitidos | Denegados |
|---|---:|---:|---:|
| Contraseña tradicional | 2 | 1 | 1 |
| Biométrica | 2 | 1 | 1 |
| OAuth 2.0 | 2 | 1 | 1 |
| **Total** | **6** | **3** | **3** |

### Detalle de las pruebas

**1. Contraseña tradicional**
- Primer intento: acceso permitido.
- Segundo intento: acceso denegado por credencial incorrecta.

**2. Autenticación biométrica**
- Primer intento: acceso permitido.
- Segundo intento: acceso denegado porque el token no coincide con el registrado.

**3. OAuth 2.0**
- Primer intento: acceso permitido.
- Segundo intento: acceso denegado porque el token no coincide con el registrado.

## Conceptos de programación aplicados

- **Interfaces:** utilización de `MecanismoAutenticacion` para establecer un contrato común.
- **Polimorfismo:** el controlador trabaja con diferentes mecanismos mediante una misma referencia de interfaz.
- **Abstracción:** separación entre la lógica de autenticación y la forma específica de validar cada identidad.
- **Encapsulamiento:** utilización de atributos privados y colecciones internas para almacenar credenciales.
- **Sobrescritura de métodos:** implementación de `validarIdentidad()` y `getNombreMecanismo()` en cada mecanismo.
- **Colecciones:** utilización de `HashMap` y `Map` para almacenar usuarios, contraseñas y tokens.
- **Manejo de excepciones:** utilización de `IllegalArgumentException` para impedir mecanismos nulos en el controlador.
- **Separación de responsabilidades:** cada mecanismo realiza su propia validación, mientras el controlador administra los accesos.

## Tecnologías utilizadas

- Lenguaje: Java.
- Versión mínima: Java 11.
- Entorno de desarrollo: IntelliJ IDEA.
- Colecciones: `HashMap` y `Map`.
- Programación orientada a objetos (POO).

## Ejecución del proyecto

<img width="930" height="209" alt="image" src="https://github.com/user-attachments/assets/14579670-7d74-44f3-8982-6dc3a400ad11" />

## Estructura del proyecto

```text
SistemaAutenticacion/
├── src/
│   └── SistemaAutenticacion/
│       ├── MecanismoAutenticacion.java
│       ├── AuthPasswordTradicional.java
│       ├── AuthBiometrica.java
│       ├── AuthOAuthProveedor.java
│       ├── ControladorAcceso.java
│       └── Main.java
└── README.md
```

## Objetivo del ejercicio

Comprender cómo utilizar interfaces y polimorfismo para implementar diferentes mecanismos de autenticación dentro de un mismo sistema.

El ejercicio demuestra cómo es posible intercambiar comportamientos mediante una interfaz común, evitando que el controlador dependa de implementaciones específicas y facilitando la incorporación de nuevos métodos de autenticación.
