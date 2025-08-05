import java.util.Arrays;
import java.util.Scanner;
public class anagram{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the First String : ");
        String s1 = sc.next();
        System.out.println("Enter the Second String : ");
        String s2 = sc.next();

        if(s1.length() != s2.length()){
            System.out.println("false");
            return;
        }
        
        char[] s1array = s1.toCharArray();
        char[] s2array = s2.toCharArray();

        Arrays.sort(s1array);
        Arrays.sort(s2array);

        for(int i = 0; i < s1.length(); i++){
            if(s1array[i] != s2array[i]){
                System.out.println("false");
                return;
            }
        }

        System.out.println("true");
    }
}