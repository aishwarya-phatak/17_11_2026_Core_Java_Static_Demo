
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
//     Employee.display();           //display is a static method, so it can be called without creating an object of that class

     Employee e3 = new Employee();
     Employee e1 = new Employee(
             12412,
             "Siddhesh",
             "Pune");

     Employee empObj = new Employee(
             12321,
             "Omkar",
             "Pune");
     empObj.displayEmployeeDetails();

     IO.println("e1 is the object of Employee class");
     e1.displayEmployeeDetails();       //non-static data member

//     Example.e.displayEmployeeDetails();          //static reference variable inside the class Example

     Rectangle r1 = new Rectangle(5,5);
     Rectangle r2 = new Rectangle(10,10);

     r1.calculateArea();
     r1.calculatePerimeter();
     r1.display();

     r2.calculateArea();
     r2.calculatePerimeter();
     r2.display();
}
