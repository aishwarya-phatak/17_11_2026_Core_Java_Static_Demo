public class Rectangle {
    private int length;
    private int breadth;

    Rectangle(){
        this.length = 10;
        this.breadth = 20;
    }

    Rectangle(int length, int breadth){
        this.length = length;
        this.breadth = breadth;
    }

    public void calculateArea(){
        IO.println("Area of Rectangle is  : " + length * breadth);
    }

    public void calculatePerimeter(){
        IO.println("Perimeter is : " + (2 * (length * breadth)));
    }

    public void display(){
        IO.println("\nDisplay method of Rectangle class is called : " +
                "\nlength is : "+ length +
                "\nbreadth is  : "+ breadth);
    }
}