Este proyecto es un motor de procesamiento de eventos en tiempo real inspirado en The King of Fighters. Implementa una arquitectura robusta para gestionar la persistencia y el análisis de movimientos de combate de forma asíncrona.

🚀 Key Features
Ingesta Asíncrona: Procesamiento de eventos desacoplado mediante Apache Kafka.

Persistencia Escalable: Almacenamiento de historial de combate en PostgreSQL utilizando Spring Data JPA.

API REST: Endpoints para la ejecución de movimientos y consulta de historial.

Resiliencia: Manejo de fallos mediante grupos de consumidores y contenedores Docker.

Calidad de Código: Cobertura de lógica de negocio mediante Unit Testing (JUnit 5 & Mockito).

🛠️ Stack Tecnológico
Java 21 & Spring Boot 3.x

Apache Kafka (Message Broker)

PostgreSQL (Database)

Docker & Docker Compose (Containerization)

Spring Data JPA / Hibernate (ORM)

JUnit 5 & Mockito (Testing)

🏗️ Arquitectura del Sistema
El flujo de datos sigue el patrón Producer-Consumer:

Ingress (REST): Un controlador recibe el input del jugador.

Broker (Kafka): El evento se publica en el tópico fighter-events.

Processor (Consumer): El servicio consume el evento, aplica lógica de negocio y persiste el resultado.

Query Layer: Un endpoint GET permite recuperar el historial de la base de datos en tiempo real.

🛠️ Configuración y Despliegue
1. Infraestructura con Docker
Bash
docker-compose up -d
Levanta instancias de Kafka, Zookeeper y PostgreSQL totalmente configuradas.

2. Ejecución del Proyecto
Bash
mvn clean install
mvn spring-boot:run
🧪 Pruebas Unitarias
Para validar la lógica de negocio sin depender de la infraestructura externa:

Bash
mvn test
🕹️ API Endpoints
Ejecutar Movimiento (POST)
http://localhost:8080/api/battle/execute

Body:

JSON
{
    "characterName": "Clark Still",
    "moveName": "Ultra Argentine Backbreaker",
    "input": "hcb x2 + AC",
    "isSpecial": true
}

Consultar Historial (GET)
http://localhost:8080/api/battle-history/all