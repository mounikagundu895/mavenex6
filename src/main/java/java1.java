import java.util.Scanner;

public class java1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name;
        int age;

        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter Age: ");
        age = sc.nextInt();

        System.out.println("Student Name: " + name);
        System.out.println("Student Age: " + age);
    }
}