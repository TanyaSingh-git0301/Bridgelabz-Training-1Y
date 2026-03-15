package JavaConstructorsAndInstance.Level1;

class Circle {

    double radius;

    Circle() {
        this(5.0);
    }

    Circle(double r) {
        radius = r;
    }

    double calculateArea() {
        return Math.PI * radius * radius;
    }

    void display() {
        System.out.println("Radius: " + radius);
        System.out.println("Area: " + calculateArea());
    }
}

