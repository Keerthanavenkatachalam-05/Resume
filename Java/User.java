import java.util.Scanner;
public class User {
    public static void main(String[] args){
        Scanner sb = new Scanner(System.in);
        String c = sb.nextLine();
        int a = sb.nextInt();
        sb.nextLine(); // Clear newline
        String b = sb.nextLine();
        double d = sb.nextDouble();
       
        System.out.println("name is " + c);
        System.out.println("age is " + a);
        System.out.println("address is " + b);
        System.out.println("mark "+ d/10);
        sb.close();
    }
}
