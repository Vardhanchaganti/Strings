	import java.util.Scanner;
	public class reverse{
		public static void main(String[] args){
			Scanner sc = new Scanner(System.in);
			System.out.print("Enter a String : ");
			String s = sc.next();
			String rev = "";
			for(int i = 0; i < s.length(); i++){
				rev = s.charAt(i) + rev;
			}
			System.out.println(rev);
		}
	}