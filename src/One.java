public class One {


    public static void main(String[] args) {
        new C();
    }


}
class A {
//    A() {
//        System.out.println("A constructor");
//    }
    A(int x){
        System.out.println("A with "+x);
    }
}

class B extends A {
    B() {
        super(3);
        System.out.println("B constructor");
    }
}

class C extends B {
    C() {
        System.out.println("C constructor");
    }
    /* What is actually happening is the Object of C is extending B so it needs fields of B so java is calling
    * super method hidden and B calls A. This is happening because of No args constructor, if no args constructor
    * is not defined in Parent class then explicitly we have to use super keyword. In case Parent Class Constructor
    * is private then we get compile time error. To enable this constructor must be public or protected. This results
    * in Denial of Object Creation or Singleton Pattern */
}


