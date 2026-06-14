import java.util.Scanner;

public class input {
	Scanner sc = new Scanner(System.in);

	void inputArray() {
		System.out.println("Enter the size of the array: ");
		int size = sc.nextInt();
		int[] numb = new int[size];
		System.out.println("Enter "+ size + " elements:");
		for(int i=0; i<size; i++) {
			numb[i] = sc.nextInt();
		}
		
		System.out.println("Array elemets are: ");
		for(int number: numb) {
			System.out.println(number);
		}
		
	}

}
