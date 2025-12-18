import java.util.Scanner;

class plate{
        plate(double l, double w){
            System.out.println("plate created");
            System.out.print("length "+l);
            System.out.println("cm");
            System.out.print("width "+w);
            System.out.println("cm");
    }
}
class box extends plate{
    box(double l, double w, double h){
        super(l,w);
        System.out.println("Box created");
        System.out.print("height "+h);
        System.out.println("cm");
    }
}
class woodbox extends box{
    woodbox(double l, double w, double h, double t){
        super(l,w,h);
        System.out.println("Woodbox created");
        System.out.print("Thickness "+t);
        System.out.println("cm");
    }
}

public class ConstructorDemo{
    public static void main(String[] args) {
         Scanner sc= new Scanner(System.in);
        System.out.println("Enter length(in cm):");
       double l = sc.nextDouble();
        System.out.println("Enter width(in cm):");
        double w= sc.nextDouble();
        System.out.println("Enter height(in cm):");
        double h=sc.nextDouble();
        System.out.println("Enter thickness(in cm):");
        double t=sc.nextDouble();

        new woodbox(l, w, h, t);
    }

}