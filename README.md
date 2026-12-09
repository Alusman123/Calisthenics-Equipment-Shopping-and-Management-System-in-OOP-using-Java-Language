# Calisthenics Equipment Shopping and Management System (Java OOP)

Run `App.java` in VS Code..

| Module | Where it is used |
|---|---|
| 01 Designing Methods | Methods in Main: showMenu(), addToCart(), checkout(), getFinalPrice() |
| 02 Static Methods and Fields | Equipment.totalProducts, TAX_RATE, getTotalProducts(), computeTax() |
| 03 Method Overloading | Equipment.restock(quantity) and restock(quantity, newPrice) |
| 04 Constructors | Equipment() / Equipment(name, price) / Equipment(name, price, stock) |
| 05 Encapsulation | Private fields in Equipment + getters and setters with checks |
| 06 Inheritance | PullUpBar, ParalletteBars, ResistanceBand extend Equipment |
| 07 Abstract Classes | Equipment (abstract) with getDescription() and calculateShipping() |
| 08 Interfaces | Discountable, Payable |
| 09 Polymorphism | Equipment list calling getDescription(); Payable payment = Cash or GCash |