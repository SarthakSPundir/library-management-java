import java.util.ArrayList;
import java.util.List;

public class Playground {
    public static void main(String[] args) {
        String a = "java";
        String b = "java";
        String c = new String("java");
        String d = c.intern();

        System.out.println(a == b);
        System.out.println(a == c);
        System.out.println(a.equals(c));
        System.out.println(a == d);

//        String s = "hello";
//        s.toUpperCase();
//        System.out.println(s);
//        s = s.toUpperCase();
//        System.out.println(s);

//        long start = System.currentTimeMillis();
//        String s = "";
//        for (int i = 0; i < 100000; i++) {
//            s += i;
//        }
//        System.out.println("Took " + (System.currentTimeMillis() - start) + " ms");
//
//        long start2 = System.currentTimeMillis();
//        StringBuilder stringBuilder = new StringBuilder();
//        for (int i = 0; i < 100000; i++) {
//            stringBuilder.append(i);
//        }
//        System.out.println("Took " + (System.currentTimeMillis() - start2) + " ms");

//        final List<String> list = new ArrayList<String>();
//        list.add("ok");
//        list = new ArrayList<>();

    }
}
