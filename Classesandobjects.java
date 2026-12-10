class Vivo
{
	private int mic;
	private int cam;
	void setValue()
	{
		mic=2;
		cam=40;
	}
	void display()
	{
		 System.out.println(mic);
		 System.out.println(cam);
	}
}

public class Classesandobjects
{
	public static void main(String []args)
	{
		Vivo v1 = new Vivo();
		v1.display();
		v1.setValue();
		v1.display();
		
		
	}
}