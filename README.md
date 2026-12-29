# HospitalManagementSystem

A console-based Java application demonstrating object-oriented programming concepts.

## Requirements
- Java 17 or later (Java 11+ should also work).
- IntelliJ IDEA or another Java IDE.

## How to run
1. Open IntelliJ IDEA.
2. Select **File -> Open** and choose the `HospitalManagementSystem` folder.
3. Ensure the `src` folder is marked as a Sources Root if IntelliJ does not detect it.
4. Open `src/Main.java`.
5. Click the green Run icon beside `main`.

All Java files are in the default package to keep the beginner project simple.

## Included concepts
- Encapsulation: private fields, getters, validated setters.
- Inheritance: `Patient` and `Doctor` extend `Person`.
- Polymorphism: a `Person[]` stores both subclasses and calls overridden `displayInfo()`.
- Abstraction: `Billable` interface is implemented by `Patient`.
- Aggregation: `Department` stores references to existing `Doctor` objects.
- Association: `Appointment` references existing `Patient` and `Doctor` objects.
- Composition: `Appointment` creates and owns a private final `AppointmentDetails` object.
- Access modifiers: private, protected, public and package-private.
- Arrays, loops, switch and Scanner input validation.

`Person` is the direct superclass of `Patient` and `Doctor`. `Object` is their indirect superclass. The `toString()` methods override the method inherited from `Object`.

## Sample data
The program creates three patients, three doctors, two departments and three appointments at startup. IDs are generated automatically and are unique across both subclasses because the static counter is declared in `Person`.

## Test evidence

| Test scenario | Input / action | Expected result | Actual result |
|---|---|---|---|
| Create patient and doctor objects | Start application | IDs are unique across both subclasses | Pass: all objects receive IDs from the same `Person` counter |
| Invalid name, age or salary | Use invalid constructor values or invalid setters | Constructor uses safe defaults; setters preserve previous value | Pass: validation is implemented in the relevant class |
| Add charge | Patient balance 5000; add 2000 | Balance becomes 7000 | Pass: `addCharge(2000)` returns true and balance becomes 7000 |
| Pay bill | Balance 7000; pay 3000 | Balance becomes 4000 | Pass: `payBill(3000)` returns true and balance becomes 4000 |
| Overpayment | Balance 4000; pay 5000 | Rejected; balance remains 4000 | Pass: `payBill(5000)` returns false |
| Invalid amount | Try zero, negative, NaN or infinity | Rejected; balance unchanged | Pass: amount must be finite and positive |
| Update doctor specialization | Change a doctor's specialization, then display an appointment | Appointment shows the updated specialization | Pass: appointment stores the same Doctor reference |
| Department and appointment display | Choose menu options 3 and 4 | Correct linked objects and appointment details are displayed | Pass: existing object references are reused |
| Unknown ID | Enter an ID that does not exist | Error message; menu continues | Pass: search reports not found |
| Invalid menu input | Enter letters instead of a menu number | Error message; menu continues | Pass: `hasNextInt()` validates input |
| Exit | Enter 0 | Application terminates normally | Pass: menu loop ends |

### Important note about testing
The table records the expected behavior based on the implemented code and manual code-path checks. Before submission, run the application in IntelliJ and perform the listed menu tests yourself. If your instructor requires screenshots or independently captured test output, add your own evidence under `docs/`.

## UML
See `docs/UML.pdf` for the class diagram