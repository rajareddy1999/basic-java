import java.util.*;
public class Palindrome {
//     public static void main(String args[]){
//         Scanner sc =new Scanner(System.in);
//         System.out.println("enter a string:");
//         String str =sc.nextLine();
//         String rev = new StringBuilder(str).reverse().toString();
//         // String rev ="";
//         // int len = str.length();
//         // for (int i=len-1;i>=0;i--){
//         //     rev = rev + str.charAt(i);
//         // }
//         if (str.equals(rev)){
//             System.out.println(str+" is a palindrome");
//         }
//         else{
//             System.out.println(str+" is not a palindrome");
//         }
//     }
    
// }


public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        System.out.println("enter a number:");
        int num = sc.nextInt();
        int originalnum =num;
        int rev=0;
        
        while (num!=0){
            int digit =num%10;
            rev=rev*10+digit;
            num=num/10;
        }
        if (originalnum==rev){
            System.out.println(originalnum+" is a palindrome number");
        }
        else{
            System.out.println(originalnum+" is not a palindrome number");
        }
        sc.close();
    }
    
}