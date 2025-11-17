import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        int n = 200;

        int result = IntStream.rangeClosed(2, n)
                .filter(x -> x > 1 && IntStream.rangeClosed(2, (int)Math.sqrt(x))
                        .noneMatch(i -> x % i == 0))
                .boxed().max((a,b) -> countZero(Integer.toBinaryString(a))
                        - countZero(Integer.toBinaryString(b))).orElse(-1);

        System.out.println("Найкраще число: " + result);
        System.out.println("Двіковий запис: " + Integer.toBinaryString(result));
        System.out.println("Кількість нулів: " + countZero(Integer.toBinaryString(result)));
    }

    public static int countZero(String bin)
    {
        return (int) bin.chars().filter(c -> c == '0').count();
    }
}
