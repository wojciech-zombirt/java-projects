package console;

import java.util.Iterator;
import java.util.Map;
import directory.*;

public class DirectoryPrinter {

    public void printMessage(String message) {
        System.out.println(message);
    }

    public void printDirectory(TelephoneDirectory directory) {
        System.out.println("\n===== TELEPHONE DIRECTORY =====");
        Iterator<Map.Entry<TelephoneNumber, TelephoneEntry>> iterator = directory.iterator();
        while (iterator.hasNext()) {
            Map.Entry<TelephoneNumber, TelephoneEntry> entry = iterator.next();
            System.out.println(entry.getKey() + "   " + entry.getValue().description());
        }
    }
}
