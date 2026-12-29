# Hospital Management System

Console Java application that manages patients, doctors, departments and appointments.
All names and values are fictional.

## Classes

| Class | Purpose |
|---|---|
| `Person` | Superclass: id, name, age |
| `Patient` | Extends `Person`, implements `Billable`: diagnosis, outstanding balance |
| `Doctor` | Extends `Person`: specialization, salary |
| `Billable` | Interface: `addCharge`, `payBill` |
| `Department` | Aggregation: stores existing doctors |
| `Appointment` | Association with `Patient` and `Doctor`, composition with `AppointmentDetails` |
| `AppointmentDetails` | Date, time and room of one appointment |
| `Main` | Creates objects and runs the console menu |
| `HospitalTest` | Checks the main scenarios |

UML diagram: [docs/uml.png](docs/uml.png)

## How to run

IntelliJ IDEA: open the project and run `Main` (menu) or `HospitalTest` (tests).

Terminal, from the project root (JDK 11 or newer):

```
javac -d out src/*.java
java -cp out Main
java -cp out HospitalTest
```

Decimal amounts are entered with a dot, for example `1500.50`.

## Test evidence

| Scenario | Input | Expected result | Actual result |
|---|---|---|---|
| Create patient and doctor objects | `Main` start | Unique IDs across both subclasses | IDs 1-3 for patients, 4-6 for doctors |
| Invalid constructor input | `new Doctor(" ", 150, null, -1)` | Safe defaults | Unknown, 0, Not assigned, 0.0 |
| Invalid setters | name `""`, age `121`, salary `NaN` | Values unchanged | Returned false, values unchanged |
| Charge | Menu 6, ID 1, 2000 (balance 5000) | 7000 | `Success. New balance: 7000.0` |
| Payment | Menu 7, ID 1, 3000 (balance 7000) | 4000 | `Success. New balance: 4000.0` |
| Payment above balance | Menu 7, ID 1, 5000 (balance 4000) | Rejected, unchanged | `Error: payment rejected. Balance: 4000.0` |
| Zero, negative or nonfinite amount | 0, -1, NaN, Infinity | Rejected, unchanged | Rejected, balance 4000.0 |
| Update specialization | Menu 8, ID 5, `Surgeon`, then menu 4 | Appointment shows the new value | Appointment shows `specialization: Surgeon` |
| Display departments / appointments | Menu 3, menu 4 | Correct linked objects and details | Correct doctors, patients, date, time and room |
| Unknown ID | Menu 5, ID 99 | Error, menu continues | `Error: person not found.`, menu shown again |
| Invalid menu input | `abc`, `77` | Error, menu continues | Error messages, menu continues |
| Exit | Menu 0 | Normal termination | `Goodbye!`, exit code 0 |