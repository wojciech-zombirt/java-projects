import java.util.ArrayList;

public class NumberVector {
    private ArrayList<Double> elements = new ArrayList<>();

    public void addElement(double element) {
        elements.add(element);
    }

    public double getElement(int index) {
        return elements.get(index);
    }

    public int getLength() {
        return elements.size();
    }
}
