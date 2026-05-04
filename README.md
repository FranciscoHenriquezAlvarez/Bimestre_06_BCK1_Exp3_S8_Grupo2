# LearningPlatformValidation

Proyecto desarrollado para la Evaluación Sumativa Semana 08 de la asignatura Desarrollo Backend I.

## Requisitos

- Java 17
- Maven Wrapper incluido en el proyecto
- Oracle Cloud Autonomous Database
- Oracle Wallet descargado y descomprimido
- Visual Studio Code o IDE compatible
- Postman para pruebas de endpoints

## Configuración de variables de entorno

El proyecto utiliza variables de entorno para evitar dejar credenciales reales escritas directamente en el archivo `application.properties`.

Antes de ejecutar la aplicación, se deben configurar las siguientes variables:

- `DB_USERNAME`: usuario de conexión a Oracle Cloud.
- `DB_PASSWORD`: contraseña de conexión a Oracle Cloud.
- `ORACLE_WALLET_PATH`: ruta local donde se encuentra descomprimido el Wallet de Oracle.

## Ejemplo en PowerShell

```powershell
$env:DB_USERNAME="ADMIN"
$env:DB_PASSWORD="TU_PASSWORD_DE_ORACLE"
$env:ORACLE_WALLET_PATH="C:\ruta\a\tu\wallet"