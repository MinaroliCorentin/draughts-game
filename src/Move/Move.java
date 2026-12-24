package Move;

public record Move(long pieceDelta, long capturedMask) {
    public boolean isCapture() {
        return capturedMask != 0L;
    }
}