import java.util.ArrayList;
import java.util.Arrays;

public class VectorSumProgram {
    private VectorReader reader = new VectorReader();
    private VectorAdder adder = new VectorAdder();
    private LengthMessages messages = new LengthMessages();

    public static void main(String[] args) {
        VectorSumProgram program = new VectorSumProgram();
        program.processArguments(args);
    }

    private void processArguments(String[] args) {
        try {
            processVectors(getVectorCount(args));
        } catch (InvalidVectorCountException exception) {
            System.out.println(exception.getMessage());
        } catch (NumberFormatException exception) {
            System.out.println("The number of vectors must be a whole number.");
        }
    }

    private int getVectorCount(String[] args) throws InvalidVectorCountException {
        if (args.length != 1) {
            throw new InvalidVectorCountException("Please give exactly one argument: the number of vectors.");
        }
        int vectorCount = Integer.parseInt(args[0]);
        if (vectorCount < 1) {
            throw new InvalidVectorCountException("The number of vectors must be at least 1.");
        }
        return vectorCount;
    }

    private void processVectors(int vectorCount) {
        boolean isSumDisplayed = false;
        while (!isSumDisplayed) {
            ArrayList<NumberVector> vectors = reader.readVectors(vectorCount);
            isSumDisplayed = tryToDisplaySum(vectors);
        }
    }

    private boolean tryToDisplaySum(ArrayList<NumberVector> vectors) {
        try {
            displaySum(vectors);
            return true;
        } catch (DifferentVectorsLengthsException exception) {
            int[] lengths = exception.getLengths();
            for (int i = 0; i < lengths.length; i++) {
                messages.printLength(lengths, i);
            }
            System.out.println("Please enter the vectors again.");
            return false;
        }
    }

    private void displaySum(ArrayList<NumberVector> vectors) throws DifferentVectorsLengthsException {
        double[] sum = adder.addVectors(vectors);
        System.out.println("Sum: " + Arrays.toString(sum));
    }
}
