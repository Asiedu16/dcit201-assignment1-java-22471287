Justina Asiedu

22471287

Link: https://github.com/Asiedu16/dcit201-assignment1-java-22471287/new/master?filename=README.md

q1-encapsulation

How to run

Right-click inside WalletTest.java. 

Select Run 'WalletTest.main()'.

Code Output

![1.png](Images/1.png)

![2.png](Images/2.png)

Why there is no setbalance()

 A setbalance()method would allow someone outside the class to change the wallet directly.Instead, he balance should only change through methods such as deposit(),withdraw() and transfer.These methods check the rules before changing the balance. This protects the wallet from the unauthorized or incorrect changes.

Why there is no getpin()

A getpin()method will expose the user's secret pin.
Keeping the pin private protects the user's account and prevents other people from accessing their confidential information.

What could go wrong if the balance were public

if the balance were public ,anyone using the class could change it directly without following the wallet's rules.  

q2-inheritance

How to run

Right-click inside VehicleTest.java.

Select Run 'VehicleTest.main()'.

Code Output

![3.png](Images/3.png)

![4.png](Images/4.png)

Readme answer

Vehicle
|
+----------+----------+
|          |          |
Trotro      Taxi    IntercityBus
                      |
                    VipBus

q-3 polymorphism

How to run

Right-click inside PayrollTest.java.

Select Run 'PayrollTest.main()'.

Code Output

![5.png](Images/5.png)

Readme Answer

Compile-time polymorphism is demonstrated in the Payroll class through method overloading. The two calculateBonus() methods have the same name but different parameter lists. The compiler determines which method to execute based on the arguments supplied.

Run-time polymorphism is demonstrated through method overriding in HourlyEmployee, CommissionEmployee, and Intern. These subclasses provide their own implementations of methods inherited from Employee.

The Employee[] array can store objects of all the subclasses because they inherit from Employee. When the program calls getRole() and calculatePay(), Java uses dynamic method dispatch to execute the implementation belonging to the actual object rather than simply using the parent class implementation. This is why each employee displays the correct role and calculates the correct pay.

q4-abstraction

How to run
Right-click inside NotificationTest.java.

Select Run 'NotificationTest.main()'.


Code Output

![6.png](Images/6.png)

Readme answer

Notification is an abstract class because it represents a general notification rather than a specific notification channel.
It contains common properties such as recipient and message, together with common methods such as getters and send().
However, different notification channels have different implementations of:
getChannel()
isValidRecipient()
getCost()
These methods are declared abstract and implemented by the subclasses.

Compile error

Notification is abstract; cannot be instantiated

Explanation

The compiler produces this error because an abstract class cannot be instantiated directly using the new keyword. The Notification class is incomplete because it contains abstract methods that have no implementation.
Instead, objects must be created from concrete subclasses such as:
Notification notification =
new SmsNotification("0241234567", "Hello student");
This allows the subclass to provide the implementation of the abstract methods.

Why Notification Is an Abstract Class While Schedulable Is an Interface

Notification as an Abstract Class

Notification is an abstract class because SMS, Email and Push notifications share common characteristics.

It provides:

Private final recipient and message fields.
A constructor.
Getter methods.

A common send() implementation.

Abstract methods that subclasses must implement.

It allows code reuse and ensures that all notification types follow a common structure.

Schedulable as an Interface

Schedulable is an interface because scheduling is a behaviour that only some notification types support.
SMS and Email notifications implement Schedulable, while PushNotification does not.
The interface declares the schedule(String dateTime) method, which the implementing classes provide.
An interface allows different classes to implement the same behaviour without requiring them to inherit from a common scheduling class.

AI Usage Declaration

I acknowledge that AI tools were used responsibly as a supplementary aid in preparing this assignment. Specifically, AI was used to assist with generating ideas, improving clarity, refining code structure, and checking syntax and semantic errors. However, the AI tool was not used as a substitute for my own understanding, critical thinking, or academic effort. I reviewed, evaluated, and edited the generated suggestions to ensure that the final work reflects my own understanding and meets the academic requirements of the assignment. I take full responsibility for the accuracy, originality, integrity, and final content of the work submitted.