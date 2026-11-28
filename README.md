# Design Patterns – Auto Service

Java desktop application (Swing + MySQL) for managing car service work orders, built as a seminar project for the course *Software Patterns* at the Faculty of Organizational Sciences, University of Belgrade (Prof. Dr. Siniša Vlajić).

Each GoF design pattern is applied in a separate NetBeans project on the same domain (work order – mechanic).

## Implemented patterns

| Category | Pattern | Project |
|---|---|---|
| Creational | Abstract Factory | `seminarski/AF- Auto Servis/AF-AutoServis` |
| Creational | Builder | `seminarski/BU-AutoServis` |
| Creational | Factory Method | `seminarski/FM-AutoServis/FM-AutoServis` |
| Creational | Prototype | `seminarski/PR-AutoServis` |
| Creational | Singleton | `seminarski/SI-AutoServis` |
| Structural | Adapter | `seminarski/AD-AutoServis/AD-AutoServis` |
| Structural | Bridge | `seminarski/BR-AutoServis/BR-AutoServis` |
| Structural | Composite | `seminarski/CO-AutoServis/CO-AutoServis` |
| Structural | Decorator | `seminarski/DR-AutoServis/DR-AutoServis` |
| Structural | Facade | `seminarski/FA-AutoServis/FA-AutoServis` |
| Structural | Flyweight | `seminarski/FW-AutoServis/FW-AutoServis` |
| Structural | Proxy | `seminarski/PX-AutoServis/PX-AutoServis` |
| Behavioral | Chain of Responsibility | `seminarski/COR-AutoServis/COR-AutoServis` |
| Behavioral | Command | `seminarski/COMM-AutoServis/COMM-AutoServis` |
| Behavioral | Interpreter | `seminarski/INT-AutoServis/INT-AutoServis` |
| Behavioral | Iterator | `seminarski/ITR-AutoServis/ITR-AutoServis` |
| Behavioral | Mediator | `seminarski/MED-AutoServis/MED-AutoServis` |
| Behavioral | Memento | `seminarski/MEM-AutoServis/MEM-AutoServis` |
| Behavioral | Observer | `seminarski/OBS-AutoServis/OBS-AutoServis` |
| Behavioral | State | `seminarski/ST-AutoServis/ST-AutoServis` |
| Behavioral | Strategy | `seminarski/STR-AutoServis/STR-AutoServis` |
| Behavioral | Template Method | `seminarski/TM-AutoServis/TM-AutoServis` |
| Behavioral | Visitor | `seminarski/VS-AutoServis/VS-AutoServis` |

## Tech stack

Java, Swing, JDBC, MySQL/MariaDB, NetBeans (Ant). Libraries are included in each project in `komponente/`.

## How to run

1. Create the database with `src/MySQLDatabase/autoservis.sql` (the State project uses its own database: `src/MySQLDatabase/autoservisstate.sql`).
2. Open the project in NetBeans and run it (main class `Client.Sef` for projects built on Abstract Factory, `Direktor.Sef` for projects built on Builder, `Client.PoslovniPartner` for Facade).

## Credits

The project structure is based on the framework by Prof. Dr. Siniša Vlajić (Software Engineering Laboratory – SILAB, FON).
