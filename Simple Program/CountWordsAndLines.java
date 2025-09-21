import java.util.Scanner;

public class CountWordsAndLines{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Write a Paragraph: ");
		String str =sc.nextLine();

		int wcnt,lcnt;
		wcnt=lcnt=0;

		while(!str.equalsIgnoreCase("stop")){

			str=str.trim();
			
			for(int i=0; i<str.length(); i++){
				if(Character.isSpaceChar(str.charAt(i)) && !Character.isSpaceChar(str.charAt(i-1)))
					wcnt++;
			}
			wcnt++;
			lcnt++;
			if(str.equals(""))
				wcnt--;
			str=sc.nextLine();
			
		}
		System.out.println("Count of Words:    "+wcnt);
		System.out.println("Count of Lines:    "+lcnt);
	}
}