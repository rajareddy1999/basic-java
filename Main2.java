import java.util.Scanner;

public 
class Main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
       int Upper=0;
       int Lower=0;
        int Special=0;
        int Digit=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if (Character.isUpperCase(ch)){
                Upper++;
            }
            else if(Character.isLowerCase(ch)){
                Lower++;
            }
            else if(Character.isDigit(ch)){
                Digit++;
            }
            else{
                Special++;
            }
            
        }
        System.out.println("Uppercase letters: " + Upper);
        System.out.println("Lowercase letters: " + Lower);      
        System.out.println("Digits: " + Digit);
        System.out.println("Special characters: " + Special);
        System.out.println("raja reddy");

        sc.close();
    }
    
}
