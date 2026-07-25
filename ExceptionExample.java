
public class ExceptionExample {
    public static int calc(int i) {
        if(i > 0) {
            return i + calc(i -1);
        }
        return 10/i;
    }

    public static void main(String[] args) {   
        try {
            System.out.println(calc(2));
            System.out.println("done calculation");
        } catch (ArithmeticException e) {
            e.printStackTrace();
            System.out.println("Handled Excption ");

        }
        System.out.println("After Catch");
        System.out.println(calc(2));
    }
}
