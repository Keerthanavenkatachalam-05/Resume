import java.util.Scanner;
//public class Gcd {
    
    //public static void main(String[] args){
    /*Scanner sc = new Scanner(System.in);
       StringBuilder a = new StringBuilder();
       String str = sc.nextLine();
       a.append(str);
       a.insert(3,"l");
       a.replace(2,5,"hh");
       System.out.println(a);
       String b=a.toString();
    b =  b.replace('k','a');
       System.out.println(b);
       */
       //import java.util.Scanner;

public class Gcd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Input string
        String input = sc.nextLine();
        
        // Convert string to char array
        char[] chars = input.toCharArray();

        // Loop through each character
        for (int i = 0; i < chars.length; i++) {
            char ch = chars[i];
            if(Character.isUpperCase(ch)){
                ch.toLowercase();
            }

            
        }

        // Convert array back to string and print
        
    }
}

    
   

