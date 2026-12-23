public class LengthMessages {
    private String[] names = {"first", "second", "third", "fourth", "fifth",
            "sixth", "seventh", "eighth", "ninth", "tenth"};

    public void printLength(int[] lengths, int index) {
        System.out.println("The length of the " + getName(lengths, index) + " vector is " + lengths[index] + ".");
    }

    public void printComparison(int[] lengths, int index, int otherIndex) {
        String name = getName(lengths, index);
        String otherName = getName(lengths, otherIndex);
        if (lengths[index] < lengths[otherIndex]) {
            System.out.println("The " + name + " vector is shorter than the " + otherName + " vector.");
        } else if (lengths[index] > lengths[otherIndex]) {
            System.out.println("The " + name + " vector is longer than the " + otherName + " vector.");
        }
    }

    private String getName(int[] lengths, int index) {
        if (index == lengths.length - 1) {
            return "last";
        }
        if (index < names.length) {
            return names[index];
        }
        return "number " + (index + 1);
    }
}
