import java.util.Scanner;

class Account {
    int accNo;
    double balance;

    void input(Scanner sc) {
        System.out.print("Enter account number: ");
        accNo = sc.nextInt();
        System.out.print("Enter balance: ");
        balance = sc.nextDouble();
    }

    void display() {
        System.out.println("Account No: " + accNo);
        System.out.println("Balance: " + balance);
    }
}

class Person extends Account {
    String name;
    long aadhar;

    void input(Scanner sc) {
        super.input(sc);
        sc.nextLine();
        System.out.print("Enter name: ");
        name = sc.nextLine();
        System.out.print("Enter Aadhar no: ");
        aadhar = sc.nextLong();
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Aadhar No: " + aadhar);
        super.display();
        System.out.println();
    }
}

public class AccountDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Person[] p = new Person[3];

        for (int i = 0; i < 3; i++) {
            p[i] = new Person();
            System.out.println("Enter details of person " + (i + 1));
            p[i].input(sc);
        }

        for (int i = 0; i < 3; i++) {
            p[i].display();
        }
    }
}
