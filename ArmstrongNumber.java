
import java.lang.Math;
// import java.util.Scanner;
public class ArmstrongNumber {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter a number: ");
//         int num = sc.nextInt();
//         int originalNum = num;
//         int sum = 0;
//         int digits = String.valueOf(num).length();

//         while (num > 0) {
//             int digit = num % 10;
//             sum += Math.pow(digit, digits);
//             num =num / 10;
//         }

//         if (sum == originalNum)
//             System.out.println(originalNum + " is an Armstrong Number.");
//         else
//             System.out.println(originalNum + " is not an Armstrong Number.");
//             sc.close();
//     }
// }
    public static void main(String[] args) {
        System.out.println("Armstrong numbers between 1 and 1000 are:");
        for (int i = 1; i <= 1000; i++) {
            int originalNum = i;
            int sum = 0;
            int digits = String.valueOf(i).length();
            int num = i;

            while (num > 0) {
                int digit = num % 10;
                sum += Math.pow(digit, digits);
                num = num / 10;
            }

            if (sum == originalNum) {
                System.out.print(originalNum + " ");
            }
        }
    
    }
}   