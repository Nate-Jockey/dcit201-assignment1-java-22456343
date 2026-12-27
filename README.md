# DCIT 201 Assignment 1

Name: Nathan Nyaaba Anyewine
Student ID: 22456343
Course: DCIT 201 - Programming I

GitHub Repository: https://github.com/Nate-Jockey/dcit201-assignment1-java-22456343.git

## Questions
1. Encapsulation
How to compile and run

Open the terminal inside the q1-encapsulation folder.

Compile:

javac *.java

Run:

java WalletTest

Program Output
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

README Questions

1. Why does MoMoWallet have no setBalance()?

The class does not have a setBalance() method because the balance should only change through controlled methods such as deposit() and withdraw(). This protects the wallet from unauthorized changes.

2. Why does MoMoWallet have no getPin()?

The class does not have a getPin() method because the PIN is confidential. Allowing other classes to retrieve it could expose the owner's account to unauthorized access.

3. What could go wrong if balance were public?

If balance were public, any programmer could directly increase or decrease the wallet balance without following the transaction rules. This could cause incorrect balances, unauthorized withdrawals and security problems.

### AI Tool Usage
I used AI to understand encapsulation, generate and explain Java code, fix errors, and test my Mobile Money Wallet program.