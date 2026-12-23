package console;

import java.util.List;
import directory.*;
import exceptions.*;

public class DirectoryApp {

    private final TelephoneDirectory directory = new TelephoneDirectory();
    private final DirectoryPrinter printer = new DirectoryPrinter();

    public static void main(String[] args) {
        new DirectoryApp().run();
    }

    public void run() {
        List<TelephoneEntry> samples = new SampleEntries().create();
        for (TelephoneEntry entry : samples) {
            addSafely(entry);
        }
        printer.printDirectory(directory);
    }

    private void addSafely(TelephoneEntry entry) {
        try {
            directory.add(entry);
        } catch (DuplicateNumberException e) {
            printer.printMessage(e.getMessage());
        }
    }
}
