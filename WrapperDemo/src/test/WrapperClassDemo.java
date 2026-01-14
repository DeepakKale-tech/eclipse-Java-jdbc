package test;

public class WrapperClassDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int i = 20;
		int a = 30;
		//explicit conversion --- autoboxing
		Integer itr = Integer.valueOf(i);
		
		//compiler will write internally valueOf method --- autoboxing
		Integer itr2 = a;
		
		System.out.println("i: "+i+"  itr: "+itr);
		System.out.println("a: "+a+"  itr2: "+itr2);
		
		char c ='c';
		
		Character ch = Character.valueOf(c);
		
		System.out.println("c: "+c+"  ch: "+ch);
		
		Integer s = new Integer(10);
		//Unboxing manually
		int x = s.intValue();
		//unboxing internally
		int y = s;
		
		System.out.println("x: "+x+"  y: "+y);
	}

}
