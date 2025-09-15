public class Two {

    public static void main(String[] args) {
        Parent obj = new Child();
        obj.show();         // Object type decides which method runs.
        obj.staticMethod(); // for static method reference type ( variable type )
                            // decides which method runs, it is Compile time polymorphism
    }

}

class Parent {
    void show() {
        System.out.println("Parent show");
    }
    static void staticMethod(){
        System.out.println("Parent Class static method");
    }
}

class Child extends Parent {
    @Override
    void show() {
        System.out.println("Child show");
    }
    static  void staticMethod(){
        System.out.println("Child class static method");
    }
}

