import java.util.Scanner;

public class app{
    public static void main(String[] args) {
        
        Scanner inp = new Scanner(System.in);

        System.out.print("Enter Your Name: ");
        String name = inp.nextLine();

        System.out.print("Enter Your Age: ");
        int age = inp.nextInt();
        inp.nextLine();
        
        System.out.print("Enter Your Address: ");
        String add = inp.nextLine();

    inp.close();

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Address: " + add);

        
    }
}