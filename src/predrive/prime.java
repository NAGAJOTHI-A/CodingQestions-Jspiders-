package predrive;

public class prime {
	public static boolean isprime(int n)  
	{
		boolean flag=true;
		
		for(int i=2;i<=Math.sqrt(n);i++) {
			if(n%i==0) {
				flag=false;
			}
		}
		
		return flag;
	}
	public static boolean isAmstrong(int n)  
	{
		boolean flag=true;
		int temp=n,count=0;
		int num=n,rem,sum=0;
		
		while(temp>0) {
			temp=temp/10;
			count++;
		}
		
		
		while(num>0) {
			rem=num%10;
			sum+=Math.pow(rem, count);
			
		}
		
		return flag;
	}
	
	
	public static void main(String[] args) {
		int n=1000;
        for(int i=1;i<=n;i++) {
        	if(isprime(i) ) {
              if(isAmstrong(i)) {
            	  
              }
        	}
        }
	}

}
