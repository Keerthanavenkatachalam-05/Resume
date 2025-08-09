import java.util.Scanner;
public class Fibonnacci {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int first = 0;
        int second = 1;
        int temp;
        System.out.print(first+" "+second+" ");
        for(int i=1;i<=a;i++){
            temp = first +second;
            first = second;
            second = temp;
            System.out.print(temp+" ");
        }
    }
    
}
