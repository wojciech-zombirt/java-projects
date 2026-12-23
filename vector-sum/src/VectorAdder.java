import java.util.ArrayList;

public class VectorAdder {

    public double[] addVectors(ArrayList<NumberVector> vectors) throws DifferentVectorsLengthsException {
        checkLengths(getLengths(vectors));
        double[] sum = new double[vectors.get(0).getLength()];
        for (NumberVector vector : vectors) {
            for (int i = 0; i < sum.length; i++) {
                sum[i] = sum[i] + vector.getElement(i);
            }
        }
        return sum;
    }

    private void checkLengths(int[] lengths) throws DifferentVectorsLengthsException {
        for (int length : lengths) {
            if (length != lengths[0]) {
                throw new DifferentVectorsLengthsException(lengths, "The vectors have different lengths.");
            }
        }
    }

    private int[] getLengths(ArrayList<NumberVector> vectors) {
        int[] lengths = new int[vectors.size()];
        for (int i = 0; i < lengths.length; i++) {
            lengths[i] = vectors.get(i).getLength();
        }
        return lengths;
    }
}
