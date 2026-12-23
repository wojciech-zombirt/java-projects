public class DifferentVectorsLengthsException extends Exception {
    private int[] lengths;

    public DifferentVectorsLengthsException(int[] lengths, String message) {
        super(message);
        this.lengths = lengths;
    }

    public int[] getLengths() {
        return lengths;
    }
}
