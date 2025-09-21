import java.util.Spliterator;
import java.util.function.LongConsumer;

public final class LongArraySpliterator implements Spliterator.OfLong {
    private static final int SPLIT_THRESHOLD = 4;

    private final long[] source;
    private final int endIndex;
    private int currentIndex;

    public LongArraySpliterator(final long[] source) {
        this(source, source.length, 0);
    }

    private LongArraySpliterator(final long[] source, final int endIndex, final int currentIndex) {
        this.source = source;
        this.endIndex = endIndex;
        this.currentIndex = currentIndex;
    }

    @Override
    public Spliterator.OfLong trySplit() {
        if (remainingElements() < SPLIT_THRESHOLD) {
            return null;
        }
        final int middle = currentIndex + remainingElements() / 2;
        final LongArraySpliterator prefix = new LongArraySpliterator(source, middle, currentIndex);
        currentIndex = middle;
        return prefix;
    }

    @Override
    public long estimateSize() {
        return remainingElements();
    }

    @Override
    public int characteristics() {
        return ORDERED | NONNULL | SIZED | SUBSIZED;
    }

    @Override
    public boolean tryAdvance(final LongConsumer action) {
        if (currentIndex < endIndex) {
            action.accept(source[currentIndex++]);
            return true;
        }
        return false;
    }

    private int remainingElements() {
        return endIndex - currentIndex;
    }
}
