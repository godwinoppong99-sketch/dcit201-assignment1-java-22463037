# DCIT 201 Assignment 1: Object-Oriented Programming in Java

**Name:** Godwin Oppong  
**Student ID:** 22463037  
**Repository:** https://github.com/godwinoppong99-sketch/dcit201-assignment1-java-22463037

This assignment demonstrates encapsulation, inheritance, polymorphism, and abstraction. Each question is in a separate folder and has no package declaration.

## Running the programs

Use JDK 16 or newer. From a terminal, enter a question folder, compile its Java files, and run its test class:

```text
cd q1-encapsulation
javac *.java
java WalletTest
```

For the other folders, use these commands:

```text
cd ..\q2-inheritance
javac *.java
java VehicleTest

cd ..\q3-polymorphism
javac *.java
java PayrollTest

cd ..\q4-abstraction
javac *.java
java NotificationTest
```

Run each block from the repository root in a separate terminal, or return to the root with `cd ..` between questions.

## Question 1: Encapsulation

`MoMoWallet` keeps its PIN and balance private. The class has no `setBalance()` because callers could otherwise skip deposit and withdrawal rules, create an invalid balance, or bypass the daily limit. It has no `getPin()` because exposing the PIN would reveal a credential that should only be checked inside the wallet. Making `balance` public would let any code overwrite it, including setting it negative or increasing it without a valid deposit.

Output:

```text
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Transfer to Kojo: true
Withdrawal above balance: false
Withdrawal above daily limit: false
PIN changed: true
Invalid phone caught: Phone number must be 10 digits starting with 0.
Ama Mensah (024****567): GHS 6500.00
Kojo Asare (055****543): GHS 1000.00
```

## Question 2: Inheritance

Class hierarchy:

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

`Taxi` cannot override `getRegistrationNumber()` because the method is declared `final` in `Vehicle`. Attempting to add this method to `Taxi`:

```java
@Override
public String getRegistrationNumber() { return "override"; }
```

produces this compiler error:

```text
Taxi.java:11: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "override"; }
                  ^
  overridden method is final
1 error
```

Output:

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Legon - Circle | 20 km fare: GHS 21.00
Reg: GW-5678-25 | Capacity: 4 | A/C: Yes | 20 km fare: GHS 40.80
Reg: GT-2468-26 | Capacity: 50 | Company: City Express | 20 km fare: GHS 50.00
Reg: GS-1357-27 | Capacity: 32 | Company: VIP Jeoun | Wi-Fi: Yes | 20 km fare: GHS 105.00
```

## Question 3: Polymorphism

Compile-time polymorphism appears in the overloaded `Payroll.calculateBonus(Employee)` and `Payroll.calculateBonus(Employee, double)` methods. Run-time polymorphism appears when the `Employee[]` loop calls overridden `calculatePay()` and `getRole()` methods. Each object supplies its own implementation, so an hourly employee reports the hourly role and overtime pay even though the reference type is `Employee`.

Output:

```text
ST001 | Ama Mensah | Salaried | Pay: GHS 5000.00
ST002 | Kojo Asare | Hourly | Pay: GHS 3500.00
ST003 | Esi Boateng | Commission | Pay: GHS 2500.00
ST004 | Yaw Owusu | Intern | Pay: GHS 1200.00
Total payroll: GHS 12200.00
Ama 10% bonus: GHS 500.00
Ama 15% bonus: GHS 750.00
Ama Mensah is on a fixed amount.
Kojo Asare worked 170.0 hours.
Esi Boateng sold GHS 10000.00.
Yaw Owusu is on a fixed amount.
```

## Question 4: Abstraction

`Notification` is an abstract class because SMS, email, and push notifications share recipient and message state, while each channel must provide its own validation, cost, and channel name. `Schedulable` is an interface because it describes an optional capability: SMS and email can be scheduled, while push notifications do not implement that capability.

Trying to instantiate the abstract class directly:

```java
Notification notification = new Notification("recipient", "message");
```

produces this compiler error:

```text
NotificationErrorTest.java:3: error: Notification is abstract; cannot be instantiated
        Notification notification = new Notification("recipient", "message");
                                    ^
1 error
```

Output:

```text
SMS to 0241234567: Your registration is confirmed... (GHS 0.05)
SMS to 0551234567: This long SMS demonstrates cha... (GHS 0.10)
Email to ama@example.com: Your course materials are now ... (GHS 0.00)
Push to tok_abcdef12345: A new notice is available in y... (GHS 0.00)
Failed: invalid recipient for Email.
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2026-12-17 09:00
SMS to 0551234567 scheduled for 2026-12-17 09:00
Email to ama@example.com scheduled for 2026-12-17 09:00
```

## AI use statement

I used AI to help draft and review my code, check whether it had problems, and correct problems found.


