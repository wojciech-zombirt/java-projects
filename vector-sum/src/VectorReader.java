import java.util.ArrayList;
import java.util.Scanner;

public class VectorReader {
    private Scanner scanner = new Scanner(System.in);

    public ArrayList<NumberVector> readVectors(int vectorCount) {
        System.out.println("Enter " + vectorCount + " vectors, one per line, elements separated by commas:");
        ArrayList<NumberVector> vectors = new ArrayList<>();
        for (int i = 0; i < vectorCount; i++) {
            vectors.add(readVector());
        }
        return vectors;
    }

    private NumberVector readVector() {
        String[] elements = scanner.nextLine().split(",");
        NumberVector vector = new NumberVector();
        for (String element : elements) {
            addIfNumber(vector, element);
        }
        return vector;
    }

    private void addIfNumber(NumberVector vector, String element) {
        try {
            vector.addElement(Double.parseDouble(element));
        } catch (NumberFormatException exception) {
            System.out.println("Ignored: " + element);
        }
    }
}
