package Accenture;

public class Second {

	//print last consonant
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="asdfguihj";
		String str1=str.replaceAll("[aeiou]","");
        System.out.println(str1.charAt(str1.length()-3));
	}

}
