import java.util.Scanner;
public class count_number {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the data:");
		String data = sc.nextLine();

		int letters = 0;
		int digits = 0;

		for(int i = 0;i<data.length();i++) {
			char values = data.charAt(i);
			if(Character.isAlphabetic(values)) {
				letters += 1;
			}
			else if (Character.isDigit(values)){
				digits += 1;
			}
		}
		System.out.println("Letters:"+letters);
		System.out.println("Digits:"+digits);
	}
}
