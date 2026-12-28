# DCIT 201 Assignment 1: OOP Principles in Java

**Name:** Bright Bortey Sackey
**Student ID:** 22468444
**Repository:** https://github.com/sackeybright30-blip/dcit201-assignment1-java-22468444

Requires Java 16 or later.

## How to run, output and answers

### Question 1: Encapsulation

```
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```
Deposit 8000: true
Deposit -50: false
Withdraw 100, wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to self: false
Transfer to null: false
Kofi withdraws 1000 (more than balance): false
Withdraw 4500 (breaks daily limit): false
Change PIN, wrong old PIN: false
Change PIN, bad new PIN: false
Change PIN: true
Invalid phone caught: Phone number must be 10 digits starting with 0
Invalid PIN caught: PIN must be exactly 4 digits
Ama transactions: 3
Ama Mensah (024****567): GHS 7200.00
Kofi Boateng (055****543): GHS 300.00
```

**In your README:** There is no `setBalance()` because the balance should only change through `deposit`, `withdraw` and `transfer`, which check the rules and count transactions. There is no `getPin()` because the PIN is secret; the class only needs to compare it. If `balance` were public, any code could write `wallet.balance = 1000000;` or make it negative, skipping the PIN check, the daily limit and the transaction count.

### Question 2: Inheritance

```
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
  Fare for 20 km: GHS 19.00
Reg: GW-2345-23 | Capacity: 4 | A/C: Yes
  Fare for 20 km: GHS 48.00
Reg: AS-3456-22 | Capacity: 45 | Company: STC
  Fare for 20 km: GHS 70.00
Reg: GT-4567-24 | Capacity: 30 | Company: VIP Transport | Wi-Fi: Yes
  Fare for 20 km: GHS 135.00
```

**Class hierarchy:**

```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

**Overriding `getRegistrationNumber()` in Taxi** gives:

```
Taxi.java:24: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "X"; }
                  ^
  overridden method is final
1 error
```

The method is declared `final` in `Vehicle`, so no subclass may override it. This guarantees every vehicle returns its registration number the same way.

### Question 3: Polymorphism

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```
S001 | Akua Owusu | Salaried | GHS 4500.00
S002 | Yaw Darko | Hourly | GHS 3500.00
S003 | Esi Appiah | Commission | GHS 3500.00
S004 | Kwame Asare | Intern | GHS 1200.00
Total payroll: GHS 12700.00
Default bonus for Akua Owusu: GHS 450.00
15% bonus for Akua Owusu: GHS 675.00
Akua Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Esi Appiah sold GHS 30000.00
Kwame Asare is on a fixed amount
```

**Compile-time polymorphism:** the two `calculateBonus` methods in `Payroll` are overloaded. The compiler picks one from the arguments.

**Run-time polymorphism:** `calculatePay()` and `getRole()` are overridden in the subclasses. Java picks the version when the program runs.

Each employee prints the correct role although the array type is `Employee[]` because the array holds references to objects of different classes. The array type decides which methods may be called, but the actual object decides which overridden version runs (dynamic dispatch).

### Question 4: Abstraction

```
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:

```
SMS to 0241234567: Lectures start Monday. (GHS 0.05)
SMS to 0559876543: Reminder: Reminder: Reminder: ... (GHS 0.10)
Email to student@st.ug.edu.gh: Your interim assessment result... (GHS 0.00)
Push to tok_abc123456: Library closes at 8pm. (GHS 0.00)
FAILED: invalid Email recipient: wrong-address
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-11 08:00
SMS to 0559876543 scheduled for 2027-01-11 08:00
Email to student@st.ug.edu.gh scheduled for 2027-01-11 08:00
```

**Trying `new Notification(...)`** gives:

```
NotificationTest.java:7: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error
```

`Notification` is abstract: it has methods with no body, so an object of it would be incomplete.

`Notification` is an abstract class because all channels are kinds of notification that share fields, a constructor and the `final send()` method. `Schedulable` is an interface because it is only an ability that some channels have (SMS and email) and others do not (push). A class can extend one class but implement several interfaces.


### I used AI
I wrote the code and answers my self from the assignment questions ,and i used AI for guidance and correcting errors 