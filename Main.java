import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] words = s.split(" ");
        String result = "";

        for (int i = 0; i < words.length; i++) {
            if ((i + 1) % 2 != 0) { 
                result += words[i].toUpperCase() + " ";
            } else { 
                String rev = "";
                for (int j = words[i].length() - 1; j >= 0; j--) {
                    rev += words[i].charAt(j);
                }
                result += rev + " ";
            }
        }

        System.out.println(result.trim());
        sc.close();
    }
}