package o1_literals;

class Manufacturer
{
    void sellLaptop()
	{
		System.out.println("we sell laptop");
	}
}

class Dell extends Manufacturer
{
	 void sellLaptop()
	{
		System.out.println("we sell Dell laptop");
	}
}

class Mi extends Manufacturer
{
 void sellLaptop()
 {
	 System.out.println("we sell Mi laptop");
 }
}

class Amazon
{
	void sellEverything(Manufacturer m)
	{ 
		m.sellLaptop();
	}
}

public class User {
	public static void main(String[] args) {
//		Manufacturer m= new Manufacturer();
//		m.sellLaptop();
//		Dell d=new Dell();
//		d.sellLaptop();
		Mi m= new Mi();
		//m.sellLaptop();	
		Amazon a= new Amazon();
		a.sellEverything(m);
	}
}
