import java.util.Scanner;

class Sheet {
    double length, width;

    double getCost() {
        return length * width * 40;
    }
}

class Box extends Sheet {
    double height;

    double getCost() {
        return length * width * height * 60;
    }
}

public class PlasticCost {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Sheet s = new Sheet();
        System.out.println("Enter length and width of sheet:");
        s.length = sc.nextDouble();
        s.width = sc.nextDouble();
        System.out.println("Cost of sheet = Rs " + s.getCost());

        Box b = new Box();
        System.out.println("Enter length, width and height of box:");
        b.length = sc.nextDouble();
        b.width = sc.nextDouble();
        b.height = sc.nextDouble();
        System.out.println("Cost of box = Rs " + b.getCost());
    }
}
