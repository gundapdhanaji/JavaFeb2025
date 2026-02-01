package Java8;

@FunctionalInterface
interface LambdaInterface{
    void test(int a, String b);
}

class DD{
    public static void main(String[] args) {

        LambdaInterface dd = (int aaa, String bbb) ->{
            System.out.println("Two Parameters in a method "+aaa + " "+bbb);
        };
        dd.test(1000,"Dhanaji");
    }

}
public class IntroToLambda {
    public static void main(String[] args) {
        LambdaInterface lambdaInterface = (int a, String name) -> {
            System.out.println("Test method Implemented "+" "+a + " "+name);
        };

        lambdaInterface.test(100,"Dhanaji");
    }
}

@FunctionalInterface
interface BBBB{
    int addition(int a, int b);
}
class AAAA{
    public static void main(String[] args) {
        BBBB bbbb = (int a, int b) ->{
            int c = a + b;
            System.out.println("Addition of 2 numbers : "+c);
            return c;
        };

    }
}