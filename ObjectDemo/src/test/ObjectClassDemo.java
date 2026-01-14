package test;

public class ObjectClassDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ObjectClassDemo o1 = new ObjectClassDemo();
		
		System.out.println(o1.toString());
		System.out.println(o1.getClass().getName());
		
		Integer i = new Integer(10);
		Integer j = new Integer(10);
		System.out.println(i.equals(j));
		
		String s1 = new String("Sham");
		String s2 = new String("Sham");
		System.out.println(s1.equals(s2));
	}

}
