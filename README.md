Box Management System

A Spring Boot REST API for managing delivery boxes and their items.
It allows:

creating boxes,

loading them with items,

checking box status,

enforcing weight/battery rules.

 Technologies

Java 21

Spring Boot 3.5.6

Spring Data JPA

H2 Database (in-memory)

Maven

Jakarta Validation

Setup & Run
 1 Requirements

Java 21

Maven

IDE (VS Code / IntelliJ / Eclipse)

 2 Build
mvn clean install

 3 Run
mvn spring-boot:run


Once it starts, the app runs at:
 http://localhost:8080

 Database (H2 Console)

To view your data:

Visit http://localhost:8080/h2-console

Update JDBC URL to:

jdbc:h2:mem:testdb


Username: sa

Password: (leave blank)

Click Connect

Preloaded Data

All data loads automatically from src/main/resources/data.sql.

Boxes
ID	TXREF	Weight Limit	Battery	State
1	BOX001	500	90	IDLE
2	BOX002	400	80	LOADING
3	BOX003	350	65	LOADED
4	BOX004	300	40	DELIVERING
5	BOX005	200	30	RETURNING
6	BOX006	450	95	DELIVERED
Items (examples)
ID	NAME	WEIGHT	CODE	BOX_ID
1	item_1	50	ITEM_001	1
2	item_2	60	ITEM_002	1
3	item_3	80	ITEM_003	1
Validation Rules
Field	Constraint
Box weight limit	≤ 500g
Battery capacity	0–100%
Item name	Letters, numbers, _, -
Item code	Uppercase letters, numbers, _
Prevent loading if	Total weight > weight limit
Prevent loading if	Battery < 25% and state = LOADING
API Endpoints
Box Endpoints
➕ Create a new box

POST /api/boxes

{
  "txref": "BOX007",
  "weightLimit": 300,
  "batteryCapacity": 80
}


Response:

{
  "id": 7,
  "txref": "BOX007",
  "weightLimit": 300,
  "batteryCapacity": 80,
  "state": "IDLE"
}

Load items into a box

POST /api/boxes/{id}/load

[
  { "name": "item_A", "weight": 100, "code": "ITEM_A1" },
  { "name": "item_B", "weight": 120, "code": "ITEM_B2" }
]


Response:

{
  "id": 1,
  "txref": "BOX001",
  "state": "LOADING",
  "batteryCapacity": 90
}

Get items inside a box

GET /api/boxes/{id}/items
Example Response:

[
  { "id": 1, "name": "item_1", "weight": 50, "code": "ITEM_001", "boxId": 1, "boxTxref": "BOX001" },
  { "id": 2, "name": "item_2", "weight": 60, "code": "ITEM_002", "boxId": 1, "boxTxref": "BOX001" }
]

Check battery level

GET /api/boxes/{id}/battery
Response:

90

Check available boxes

GET /api/boxes/available
Response:

[
  { "id": 1, "txref": "BOX001", "state": "IDLE" },
  { "id": 3, "txref": "BOX003", "state": "LOADED" }
]

Box status overview

GET /api/boxes/status
Shows overweight and low battery flags.
Response:

[
  {
    "id": 1,
    "txref": "BOX001",
    "weightLimit": 500,
    "batteryCapacity": 90,
    "state": "IDLE",
    "overWeight": false,
    "lowBattery": false
  },
  {
    "id": 5,
    "txref": "BOX005",
    "weightLimit": 200,
    "batteryCapacity": 30,
    "state": "RETURNING",
    "overWeight": true,
    "lowBattery": false
  }
]

Item Endpoints
➕ Create an item

POST /api/boxes/items

{
  "name": "item_demo",
  "weight": 80,
  "code": "ITEM_999"
}


Response:

{
  "id": 7,
  "name": "item_demo",
  "weight": 80,
  "code": "ITEM_999"
}

Get all items

GET /api/boxes/items
Response:

[
  { "id": 1, "name": "item_1", "weight": 50, "code": "ITEM_001", "boxId": 1, "boxTxref": "BOX001" },
  { "id": 2, "name": "item_2", "weight": 60, "code": "ITEM_002", "boxId": 1, "boxTxref": "BOX001" }
]

Get item by ID

GET /api/boxes/items/{id}
Example Response:

{
  "id": 1,
  "name": "item_1",
  "weight": 50,
  "code": "ITEM_001",
  "boxId": 1,
  "boxTxref": "BOX001"
}

Testing

To run unit tests (if provided in src/test/java):

mvn test

Developed for Assessment

This project meets the assessment requirements:

Includes a README with build/run/test instructions

Automatically preloads data into the H2 database

Enforces validation rules for weight and battery

Provides clear API endpoints for all operations