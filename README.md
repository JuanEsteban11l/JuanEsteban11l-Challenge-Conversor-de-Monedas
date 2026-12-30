# Conversor de Monedas

Programa de consola en Java que convierte entre dólar, peso argentino, real brasileño y peso colombiano con tasas actuales de [ExchangeRate-API](https://www.exchangerate-api.com/).

## Requisitos

- Java 21 o superior
- Una clave gratuita de [ExchangeRate-API](https://www.exchangerate-api.com/)

No hace falta instalar Maven: el proyecto incluye `mvnw`, que lo descarga solo.

## Cómo ejecutarlo

En PowerShell, desde la carpeta del proyecto:

```powershell
$env:EXCHANGE_RATE_API_KEY = "tu_clave"
.\mvnw.cmd -q compile exec:java
```

En Linux o macOS:

```bash
export EXCHANGE_RATE_API_KEY="tu_clave"
sh mvnw -q compile exec:java
```

La clave se lee de una variable de entorno para que nunca quede escrita en el código.

## Pruebas

```powershell
.\mvnw.cmd test
```

## Estructura

| Archivo | Qué hace |
|---|---|
| `src/Main.java` | Muestra el menú y lee lo que escribe el usuario |
| `src/Conversor.java` | Elige las monedas y calcula el resultado |
| `src/Api.java` | Pide la tasa de cambio al servicio |
