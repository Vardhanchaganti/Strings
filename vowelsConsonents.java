import java.util.Scanner;
public class vowelsConsonents{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the String : ");
        String s = sc.nextLine();
        s = s.toLowerCase();
        int length = 0;
        int vowel = 0;
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) <= 'z' && s.charAt(i)>='a'){
                if(s.charAt(i) == 'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i' || s.charAt(i) == 'o' || s.charAt(i) == 'u'){
                    vowel++;
                }
                length++;
            }
        }
        System.out.println(vowel);
        System.out.println(length-vowel);
    }
}