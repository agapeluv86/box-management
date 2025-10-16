Box Management System

A Spring Boot RESTful API for managing boxes and their items.
Implements constraints for weight limits, battery levels, and box states.

Features

Create boxes and items

Load boxes with items

Check loaded items per box

Check available boxes for loading

Check box battery level

Prevent loading when:

Box weight limit is exceeded

Battery level is below 25% during LOADING state

 Tech Stack

Java 17

Spring Boot 3

Spring Data JPA

H2 In-Memory Database

Maven

Jakarta Validation

 Build & Run Instructions
Build
mvn clean install

Run
mvn spring-boot:run


The application starts at:

http://localhost:8080

 Test API Endpoints

You can test with Postman or curl.

1 Create a Box

POST /api/boxes

{
  "txref": "BOX007",
  "weightLimit": 450,
  "batteryCapacity": 80
}

2 Load Box with Items

POST /api/boxes/1/load

[
  { "name": "item_1", "weight": 100, "code": "ITEM_001" },
  { "name": "item_2", "weight": 150, "code": "ITEM_002" }
]

3 Get All Boxes Status

GET /api/boxes/status

4 Get Items in a Box

GET /api/boxes/1/items

5 Check Battery

GET /api/boxes/1/battery

 Preloaded Data

Defined in src/main/resources/data.sql.

Boxes automatically load on startup with:

Various states (IDLE, LOADING, LOADED, DELIVERING, etc.)

Items per box (5 each)

Tests weight and low-battery conditions.

Project Structure
box-management/
 ├── pom.xml
 ├── README.md
 ├── src/
 │   ├── main/java/com/example/boxmanagement/
 │   │   ├── BoxManagementApplication.java
 │   │   ├── controller/BoxController.java
 │   │   ├── service/{BoxService.java, ItemService.java}
 │   │   ├── dto/{BoxRequest.java, BoxResponse.java, ItemRequest.java, ItemResponse.java}
 │   │   ├── model/{Box.java, Item.java}
 │   │   ├── repository/{BoxRepository.java, ItemRepository.java}
 │   │   └── enums/BoxState.java
 │   └── resources/{application.properties, data.sql}
 └── test/java/com/example/boxmanagement/BoxManagementApplicationTests.java

 Author

Owagbemi Olushola
owainternational@gmail.com
Submitted on: October 16, 2025