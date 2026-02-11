# KOF Event-Driven Engine with Apache Kafka
Este proyecto genera procesamiento de eventos en tiempo real inspirado en **The King of Fighters**. Utiliza una arquitectura orientada a eventos (EDA) para recibir, procesar y validar movimientos de combate de forma asíncrona.

## Tecnologías Utilizadas

* **Java 21** & **Spring Boot 3.x**
* **Apache Kafka** (Message Broker)
* **Docker & Docker Compose** (Containerization)
* **Jackson** (JSON Serialization/Deserialization)
* **Maven** (Dependency Management)

## Arquitectura del Sistema

El sistema se divide en tres capas principales:

1.  **Producer (Controller):** Expone un endpoint REST para recibir los inputs de los jugadores (Personaje, Movimiento, Frame Data).
2.  **Message Broker (Kafka):** Un topic llamado `kof-match-events` con 3 particiones que gestiona el flujo de datos.
3.  **Consumer (Service):** Escucha el topic, procesa la lógica de combate y valida si el movimiento es un "Efecto Especial".

## 🛠️ Configuración y Despliegue

### 1. Levantar la Infraestructura (Docker)
Asegúrate de tener Docker abierto y ejecuta el siguiente comando en la raíz del proyecto para levantar **Zookeeper** y **Kafka**:

## bash
docker-compose up -d


## Ejecutar la Aplicación
## Lanza el proyecto desde tu IDE o mediante la terminal:

mvn clean install
mvn spring-boot:run

## La aplicación estará escuchando en el puerto 8081.

## Cómo probar el motor (API Testing)
## Manda un POST a la siguiente ruta para ejecutar un movimiento de Clark Still:

URL: http://localhost:8081/v1/kof/battle/execute-move

## Body (JSON):

{
    "characterName": "Clark Still",
    "moveName": "Ultra Argentine Backbreaker",
    "input": "hcb x2 + AC",
    "frameData": 5,
    "isSpecial": true
}


## Salida esperada en Consola:
Plaintext
[MATCH ENGINE] Validando: Clark Still lanzó hcb x2 + AC
🔥 ¡EFECTO ESPECIAL ACTIVADO! 🥊