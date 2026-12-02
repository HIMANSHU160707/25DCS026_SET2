SET B - Restaurant Billing Counters

Project structure:
src/
  kitchen/
    model/
      Menu.java
      ItemUnavailableException.java
      DaySales.java
      Counter.java
      DineInCounter.java
      OnlineCounter.java
    app/
      Main.java

How to run:
1. Open the project in Eclipse, IntelliJ IDEA, or NetBeans.
2. Make sure the package names match the folder structure.
3. Run kitchen.app.Main.

Expected final summary:
---- Day summary ----
Dine-in: 3 bill(s), 1 rejected, Rs. 760
Online: 3 bill(s), 1 rejected, Rs. 820
Total bills: 6
Rejected: 2
Day total: Rs. 1580

The individual bill lines can appear in a different order because both counters run concurrently.
