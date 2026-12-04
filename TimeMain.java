public class Main {

    public static void main(String[] args) {

        Time t1 = new Time(14, 35, 59);

        System.out.println(t1);

        t1.incrementSecond();

        System.out.println(t1);

        t1.decrementSecond();

        System.out.println(t1);

        Time t2 = new Time(2, 40, 30);

        Time result = t1.add(t2);

        System.out.println(result);
    }
}