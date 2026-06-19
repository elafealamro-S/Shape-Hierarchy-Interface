# Shape Hierarchy Application (OOP Interface & Polymorphism)

A Java console application that models a geometric hierarchy (`Point` ➔ `Circle` ➔ `Cylinder`) using a central `Shape` interface to demonstrate pure polymorphic behavior.

## 🚀 How it Works
The project structures geometric entities through strict OOP inheritance and interface implementation:
* **`Shape` Interface:** Defines the contract with abstract methods (`getName`, `area`, `volume`).
* **`Point` Class:** Implements `Shape` to represent a 2D coordinate $(X, Y)$.
* **`Circle` Class:** Extends `Point` adding a `radius` to calculate circular area.
* **`Cylinder` Class:** Extends `Circle` adding `height` to calculate 3D volume and surface area.

A polymorphic array (`Shape[]`) handles all distinct objects uniformly at runtime to execute their overridden logic.

## 💻 Sample Output
```text
Point: [7, 11]
Circle: Center = [22, 8]; Radius = 3.500000
Cylinder: Center = [10, 10]; Radius = 3.300000; Height = 10.000000


Point: [7, 11]
Area = 0.00
Volume = 0.00


Circle: Center = [22, 8]; Radius = 3.50
Area = 38.48
Volume = 0.00


Cylinder: Center = [10, 10]; Radius = 3.30
Area = 275.77
Volume = 342.12
