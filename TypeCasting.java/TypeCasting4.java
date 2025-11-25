public class TypeCasting4 {
	public static void main(String[] args) {
		byte a=100,b=100;
		//byte c=a+b; //error
//		byte c=100+100;
		int c=a+b;
		System.out.println(c);
		
		short x=100,y=100;
		//short c=a+b; //error
		int z=x+y;
		System.out.println(z);
	}
}