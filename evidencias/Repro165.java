import org.apache.commons.csv.*;

public class Repro165 {
    public static void main(String[] args) throws Exception {
        System.out.println("empty: " + CSVFormat.RFC4180.format("", "", "", ""));
        System.out.println("null:  " + CSVFormat.RFC4180.format(null, null, null, null));
        System.out.println("one:   " + CSVFormat.RFC4180.format(""));
    }
}
