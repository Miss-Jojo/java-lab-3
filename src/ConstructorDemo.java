import java.util.Scanner;

class plate{
        plate(double l, double w){
            System.out.println("plate created");
            System.out.println("length "+l+"cm");

            System.out.println("width "+w+"cm");

    }
}
class box extends plate{
    box(double l, double w, double h){
        super(l,w);
        System.out.println("Box created");
        System.out.println("height "+h+"cm");

    }
}
class woodbox extends box{
    woodbox(double l, double w, double h, double t){
        super(l,w,h);
        System.out.println("Woodbox created");
        System.out.println("Thickness "+t+"cm");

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