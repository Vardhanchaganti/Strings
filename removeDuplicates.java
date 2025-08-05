import java.util.Scanner;
public class removeDuplicates{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String : ");
        String s = sc.next();
        String result = "";
        for(int i = 0; i < s.length(); i++){
            char current = s.charAt(i);
            boolean isDuplicate = false;

            // Stores last appearance of the character
            for(int j = i+1; j < s.length(); j++){
                if(current == s.charAt(j)){
                    isDuplicate = true;
                    break;
                }
            }
            
            // for(int j = 0; j < result.length(); j++){
            //     if(current == s.charAt(j)){
            //         isDuplicate = true;
            //         break;
            //     }
            // }

            if(isDuplicate == false){
                result = result + s.charAt(i);
            }
        }
        System.out.println(result);
    }
}