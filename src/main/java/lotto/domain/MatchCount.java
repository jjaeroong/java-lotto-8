package lotto.domain;

public class MatchCount {
    private final int count;

    public MatchCount(int count) {
        this.count = count;
    }

    public boolean isSameAs(MatchCount other) {
        return this.count == other.count;
    }

    int getCountForDisplay() {
        return count;
    }
}
