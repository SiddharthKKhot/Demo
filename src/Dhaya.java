
public class Dhaya {
	public static void main(String[] args) {
		
		
		for(int i=11;i<=30;i++)
		{
			if(i%2==0)
			{
				System.out.print(i+" ");
			}
			
		}
		System.out.println();
		for(int i=30;i>=11;i--)
		{
			if(i%2!=0)
			{
				System.out.print(i+" ");
			}
			
		}
		System.out.println();
		int num=7;
		
		for(int i=1;i<=140;i++)
		{
			if(i==3)
			{
				continue;
			}
			System.out.print(i*7+" ");
		}
	}

}
