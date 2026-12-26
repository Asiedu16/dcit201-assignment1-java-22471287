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