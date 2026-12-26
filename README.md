Justina Asiedu
22471287

Link: https://github.com/Asiedu16/dcit201-assignment1-java-22471287/new/master?filename=README.md

q1-encapsulation

How to run
Right-click inside WalletTest.java.
Select Run 'WalletTest.main()'.

Output

![1.png](../../1.png)

![2.png](../../2.png)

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

Output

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

Output

Readme Answer
Compile-time polymorphism is demonstrated in the Payroll class through method overloading. The two calculateBonus() methods have the same name but different parameter lists. The compiler determines which method to execute based on the arguments supplied.

Run-time polymorphism is demonstrated through method overriding in HourlyEmployee, CommissionEmployee, and Intern. These subclasses provide their own implementations of methods inherited from Employee.

The Employee[] array can store objects of all the subclasses because they inherit from Employee. When the program calls getRole() and calculatePay(), Java uses dynamic method dispatch to execute the implementation belonging to the actual object rather than simply using the parent class implementation. This is why each employee displays the correct role and calculates the correct pay.