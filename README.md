# Name: Asiedu Herbert Kweku       ID: 22466148
GitHub Repo link: https://github.com/Herbert-arch-tech/dcit201-assignment1-java-22466148
# DCIT 201 Assignment 1

Requires JDK 16 or later.

In IntelliJ: open the test file for the question and click the green Run arrow.

From a terminal, start in the project folder.

## Question 1: Encapsulation
cd "Question 1"
javac *.java
java WalletTest
### Output:
Valid deposit of 8000: true
Invalid deposit of -50: false
Withdraw with wrong PIN: false
Successful withdrawal of 500: true
Transfer 1000 to Kofi: true
Withdraw more than balance: false
Withdraw past daily limit: false
Change PIN: true
Withdraw with old PIN: false
Withdraw with new PIN: true
Caught: Phone number must be 10 digits starting with 0 and the pin must be exactly 4 digits
Ama Mensah (024****567): GHS 6400.00
Kofi Boateng (020****543): GHS 1000.00


## Question 2: Inheritance
cd "Question 2"
javac *.java
java VehicleTest
### Output:
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00

Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00

Reg: GW-1357-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 90.00


## Question 3: Polymorphism
cd "Question 3"
javac *.java
java PayrollTest
### Output:
S001 | Akosua Asante | Salaried | GHS 4000.00
H002 | Kwame Ofori | Hourly | GHS 3500.00
C003 | Efua Owusu | Commission | GHS 2500.00
I004 | Yaw Darko | Intern | GHS 1200.00

Total payroll: GHS 11200.00
Default bonus for Kwame Ofori: GHS 350.00
15% bonus for Kwame Ofori: GHS 525.00

Akosua Asante is on a fixed amount
Kwame Ofori worked 170.0 hours
Efua Owusu sold GHS 20000.00
Yaw Darko is on a fixed amount


## Question 4: Abstraction
cd "Question 4"
javac *.java
java NotificationTest
### Output:
SMS to 0241234567: Lectures start on Monday. (GHS 0.05)
Email to ama@st.ug.edu.gh: Your exam timetable has been p... (GHS 0.00)
Push to tok_a1b2c3d4e5: Assignment 1 is due Friday. (GHS 0.00)
FAILED: invalid SMS recipient: 12345
SMS to 0209876543: Reminder: register now. Remind... (GHS 0.10)

Total cost: GHS 0.15

SMS to 0241234567 scheduled for 2027-01-11 08:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-11 08:00
SMS to 0209876543 scheduled for 2027-01-11 08:00


# In your README answers
## Question 1:
No setBalance() because the balance should only change for real reasons such as a a deposit, withdrawal or transfer. Each of these methods checks the request first and counts the transaction. A setter would let any code write wallet.setBalanca(...) and skip the validation checks.
No getPin() because nothing outside the class should access the pin  or else a wallet object could do wallet.withdraw(500,wallet.getPin()) which makes the PIN useless
If balance were public, any class could change it directly.


## Question 2:
Class hierarchy
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus

Compile Error from attempt to override in getRegistration in Taxi:
Taxi.java:21: error: getRegistrationNumber() in Taxi cannot override 
getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
    overridden method is final
1 error

Reason: getRegistrationNumber() is declared final in Vehicle, so no subclass can override it. Taxi still inherits the method and can call it, but it can't change what it does.


## Question 3:
Compile-time polymorphism is in Payroll:
    calculateBonus(Employee e)
    calculateBonus(Employee e, double percent)
both methods have the same name but different parameters. The compiler decides which one to call from the arguments provided.

Run-time polymorphism is in Employee subclasses
    HourlyEmployee and CommissionEmployee override getRole() and calculatePay().
    Intern overrides getRole() only.
It takes effect when toString() calls getRole() and calculatePay(), and when totalPayroll() calls e.calulatePay()

Employee[] only sets the type of the references in the array but does not change the objects they point to. For example, staff[1] is declared as Employee but refers to a HourlyEmployee object.

## Question 4:
Compile Error:
NotificationTest.java:4: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error

Reason: `Schedulable` is an interface because it represents an ability (scheduling), not a type of object. It allows only notifications that support scheduling, such as SMS and email, to implement `schedule()` without forcing it on push notifications. Java also allows a class to extend one class while implementing multiple interfaces.


# How AI was used in this Assignment
One the first test, there was an error which was not from my code but because I name my module with character that could not be compiled. AI explain the error, pointed out the cause and provide a solution
AI suggested the use of ternary operates and the matches() method that helped me write shorter validation codes.