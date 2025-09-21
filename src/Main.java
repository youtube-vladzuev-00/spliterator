import static java.util.stream.StreamSupport.longStream;

public final class Main {

    public static void main(final String[] args) {
        final long[] elements = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        final long sum = longStream(new LongArraySpliterator(elements), true)
                .filter(i -> i % 2 == 0)
                .sum();
        System.out.println(sum);
    }
}
