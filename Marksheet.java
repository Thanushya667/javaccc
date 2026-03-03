import java.util.Scanner;

class Marksheet {
    String name;
    int rollNo;
    int mark1, mark2, mark3;
    int total;
    double average;

    void getData() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        rollNo = sc.nextInt();

        System.out.print("Enter Mark 1: ");
        mark1 = sc.nextInt();

        System.out.print("Enter Mark 2: ");
        mark2 = sc.nextInt();

        System.out.print("Enter Mark 3: ");
        mark3 = sc.nextInt();
    }

    void calculate() {
        total = mark1 + mark2 + mark3;
        average = total / 3.0;
    }

    void display() {
        System.out.println("\n----- MARKSHEET -----");
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Mark 1: " + mark1);
        System.out.println("Mark 2: " + mark2);
        System.out.println("Mark 3: " + mark3);
        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
    }
}

public class Main {
    public static void main(String[] args) {
        Marksheet s1 = new Marksheet(); // Object creation

        s1.getData();
        s1.calculate();
        s1.display();
    }
}