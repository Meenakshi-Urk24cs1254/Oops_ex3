import java.util.Scanner;

public class occurance {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the data:");
		String text = sc.nextLine();

		String regex = " ";
		String[] arr = text.split(regex);

		int occurance = 0;

		System.out.print("Enter the word to search:");
		String search = sc.nextLine();
		for(int i = 0;i<arr.length;i++) {
			if(search.equals(arr[i])){
				occurance += 1;
			}
			else {
				continue;
			}
		}
		System.out.println("The word "+search+" is found "+occurance+" times");
	}
}