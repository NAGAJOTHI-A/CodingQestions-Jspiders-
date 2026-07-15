package datastructure;
import java.util.Stack;

public class StackValidation {
	static boolean validBarckets(String str)
	{
		Stack<Character> stack=new Stack<Character>();
		if(str.length()%2!=0)
		{
			return false;
		}
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
			if(ch=='(' || ch=='['|| ch=='{')
			{
				stack.push(ch);
			}
			else if((ch==')' && stack.pop()!='(' ||ch==']' && stack.pop()!='['|| ch=='}' && stack.pop()!='{'))
					{
				return false;
					}
			
		}
		return stack.isEmpty();
	}
	
public static void main(String[] args) {
	String str="{[()]}";
	if(validBarckets(str))
	{
		System.out.println("the valid barckets");
	}
	else {
		System.out.println("Invalid barckets");
	}
	
}
}