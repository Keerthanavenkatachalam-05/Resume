import java.util.Scanner;
public class Prime{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int temp = a;
        int pow= String.valueOf(a).length();
        int total = 0;
        while(a>0){
            int rem = a % 10;
            total += Math.pow(rem,pow);
            a=a/10;
            
        }
        if(temp == total){
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }
        
        }
    }


