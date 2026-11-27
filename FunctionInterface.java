import java.util.function.Function;

public class FunctionInterface {
    public static void main(String[] args) {
        Function<Integer,Integer> F = (n)-> n*n;
        System.out.println(F.apply(5));

        Function<String,Integer> S=(s)->s.length();
        System.out.println(S.apply("Hello Java")); 

        Function<String,String> FS = (n)-> n.toUpperCase();
        System.out.println(FS.apply("java"));

        Function<Integer,String> IS = (n)-> String.valueOf(n);
        System.out.println(IS.apply(1000));
    }
}
