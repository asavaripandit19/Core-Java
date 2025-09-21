import java.util.Scanner;

public class TestString{
	public static void main(String[] args){
		String str;
		int ccnt,scnt,dcnt;

		ccnt=dcnt=scnt=0;

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter an Input: ");
		str = sc.nextLine();

		for(int i =0; i<str.length(); i++){
			if(Character.isAlphabetic(str.charAt(i)))
				ccnt++;
			else if(Character.isDigit(str.charAt(i)))
				dcnt++;
			else
				scnt++;
		}

		System.out.println("Count of Aplhabates:        "+ccnt);
		System.out.println("Count of Digit:             "+dcnt);
		System.out.println("Count of Special Symbol:    "+scnt);

	
	

	}
}