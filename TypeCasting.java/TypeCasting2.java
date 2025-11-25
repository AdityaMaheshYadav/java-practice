public class TypeCasting2 {
    public static void main(String[] args) {
        char a='h';
        int b=a; //Implicit Typecasting or Upcasting or Widening
        System.out.println(a);
        System.out.println(b);

        int x=104;
//        char y=x; //error
        char y=(char)x; //Explicit Typecasting or Downcasting or Narrowing
        System.out.println(x);
        System.out.println(y);
    }
}