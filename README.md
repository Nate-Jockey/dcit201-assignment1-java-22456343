# DCIT 201 Assignment 1

Name: Nathan Nyaaba Anyewine
Student ID: 22456343
Course: DCIT 201 - Programming I

GitHub Repository: https://github.com/Nate-Jockey/dcit201-assignment1-java-22456343.git

## Questions
### 1. Encapsulation
### How to compile and run

Open the terminal inside the q1-encapsulation folder.

Compile:

javac *.java

Run:

java WalletTest

### Program Output
===== MOBILE MONEY WALLET TEST =====

1. VALID DEPOSIT
Deposit successful.

2. INVALID DEPOSIT
Invalid deposit amount.

3. WRONG PIN WITHDRAWAL
Incorrect PIN.

4. SUCCESSFUL WITHDRAWAL
Withdrawal successful.

5. TRANSFER
Withdrawal successful.
Deposit successful.

6. INSUFFICIENT BALANCE
Insufficient balance.

7. DAILY LIMIT TEST
Daily withdrawal limit exceeded.

8. PIN CHANGE
PIN changed successfully.

9. INVALID PHONE NUMBER
Wallet creation failed: Phone number must be 10 digits starting with 0.

===== FINAL WALLET DETAILS =====
Ama Mensah (024****567): GHS 4500.00
Kojo Mensah (055****543): GHS 500.00
Wallet 1 transactions: 3
Wallet 2 transactions: 1

### 2. Inheritance
### How to Compile and Run
1. Open the terminal in the q2-inheritance folder.
2. Compile all Java files using:

   javac *.java

3. Run the program using:
  java VehicleTest
### Program output
===== TRANSPORT FARE SYSTEM =====

Reg: GR-1234-24 | Capacity: 15 | Route: Madina to Legon
Fare for 20 km: GHS 21.00

Reg: GW-2345-25 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: GT-3456-26 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00

Reg: GP-4567-27 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 82.50

### 3. Polymorphism
### How to Compile and Run
1. Open the terminal in the q3-polymorphism folder.
2. Compile all Java files using:

   javac *.java

3. Run the program using:

   java PayrollTest
### Program output
===== STAFF PAYROLL SYSTEM =====
Staff ID: ST001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 5000.00
Staff ID: ST002 | Name: Kojo Asare | Role: Hourly | Pay: GHS 4750.00
Staff ID: ST003 | Name: Akua Boateng | Role: Commission | Pay: GHS 4000.00
Staff ID: ST004 | Name: Yaw Owusu | Role: Intern | Pay: GHS 1200.00

Total Payroll: GHS 14950.00

10% Bonus for Ama: GHS 500.00
15% Bonus for Ama: GHS 750.00

===== EMPLOYEE DESCRIPTIONS =====
Ama Mensah receives a monthly salary.
Kojo Asare worked 180.0 hours.
Akua Boateng made sales of GHS 20000.00.
Yaw Owusu receives a fixed amount.

### 4. Polymorphism
### How to Compile and Run
1. Open the terminal in the q4-abstraction folder.
2. Compile all Java files using:

   javac *.java

3. Run the program using:

   java NotificationTest

### Program output
===== SENDING NOTIFICATIONS =====
Channel: SMS | Recipient: 0241234567 | Message: Your examination timetable is ... | Cost: GHS 0.05
Channel: Email | Recipient: student@gmail.com | Message: Please check your university e... | Cost: GHS 0.00
Channel: Push Notification | Recipient: tok_1234567890 | Message: You have received a new notifi... | Cost: GHS 0.00
FAILED: Invalid recipient for SMS notification.
Channel: SMS | Recipient: 0551234567 | Message: Dear student, this is an impor... | Cost: GHS 0.10

Total Notification Cost: GHS 0.15

===== SCHEDULING NOTIFICATIONS =====
SMS scheduled for 2027-01-05 09:00 AM to 0241234567
Email scheduled for 2027-01-05 09:00 AM to student@gmail.com
SMS scheduled for 2027-01-05 09:00 AM to 0551234567

## In your README 
### 1. Encapsulation

1. Why does MoMoWallet have no setBalance()?

The class does not have a setBalance() method because the balance should only change through controlled methods such as deposit() and withdraw(). This protects the wallet from unauthorized changes.

2. Why does MoMoWallet have no getPin()?

The class does not have a getPin() method because the PIN is confidential. Allowing other classes to retrieve it could expose the owner's account to unauthorized access.

3. What could go wrong if balance were public?

If balance were public, any programmer could directly increase or decrease the wallet balance without following the transaction rules. This could cause incorrect balances, unauthorized withdrawals and security problems.

### 2. Inheritance
### Class Hierarchy

```text
              Vehicle
             /   |    \
            /    |     \
        Trotro  Taxi  IntercityBus
                         |
                         |
                       VipBus
```

### What happens if getRegistrationNumber() is overridden in Taxi?

If I try to override `getRegistrationNumber()` in the Taxi class, Java produces a compiler error:

```text
getRegistrationNumber() in Taxi cannot override
getRegistrationNumber() in Vehicle
overridden method is final
```

This happens because the `getRegistrationNumber()` method in Vehicle is declared as `final`. A final method cannot be overridden by its subclasses. This protects the method from being changed in the child classes.

### 3. Polymorphism
### Compile-Time Polymorphism
Compile-time polymorphism is demonstrated through method overloading in the Payroll class. The calculateBonus() method has two versions. One accepts an Employee object, while the other accepts an Employee object and a percentage. Java selects the correct method based on the arguments provided.

### Run-Time Polymorphism
Run-time polymorphism is demonstrated through method overriding in the Employee subclasses. HourlyEmployee, CommissionEmployee and Intern override methods inherited from Employee, such as calculatePay() and getRole().

### Why Does Each Employee Print the Correct Role?
Each employee prints the correct role because the toString() method in Employee calls getRole() instead of using a fixed role. Although the array type is Employee[], it stores different types of employee objects. Java checks the actual object type at runtime and calls the correct overridden getRole() method. This allows each employee to display the correct role.

### 4. Abstraction
### What Happens When You Try new Notification(...) in main?
When I try to create an object of the Notification class using:

Notification n = new Notification("0241234567", "Hello");

Java produces a compiler error:

Notification is abstract; cannot be instantiated.

This happens because Notification is declared as an abstract class. Abstract classes cannot be used to create objects directly. They are designed to serve as parent classes for other classes that provide implementations of their abstract methods.

### Why is Notification an Abstract Class?
Notification is an abstract class because SMS, email and push notifications share common properties such as recipient and message. It also contains abstract methods such as getChannel(), isValidRecipient() and getCost(), which must be implemented differently by each subclass.

### Why is Schedulable an Interface?
Schedulable is an interface because it defines a behaviour that a class can implement. SMS and email notifications can be scheduled, while push notifications cannot. Therefore, only the classes that support scheduling implement the Schedulable interface.


### AI Tool Usage
I used AI to understand encapsulation, generate and explain Java code, fix errors, and test my Mobile Money Wallet program.