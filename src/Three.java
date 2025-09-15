public class Three {
    public static void main(String[] args) {
                Test obj = new Test();
                obj.show(5);
//              System.out.println(obj);
    }

}

class Test {
    void show(int a) {
        System.out.println("int");
    }

    void show(Integer a) {
        System.out.println("Integer");
    }
}