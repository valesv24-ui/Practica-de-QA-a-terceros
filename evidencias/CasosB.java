import org.apache.commons.csv.*;
import java.io.*;

public class CasosB {
    public static void main(String[] args) throws Exception {
        CSVFormat f = CSVFormat.DEFAULT;
        System.out.println("CP-008 " + f.format("a,b"));
        System.out.println("CP-009 " + f.format("say \"hi\""));
        System.out.println("CP-010 " + f.builder().setQuoteMode(QuoteMode.ALL).get().format("a", null, 1));
        try {
            f.builder().setQuoteMode(QuoteMode.NONE).get();
            System.out.println("CP-011 no exception");
        } catch (Exception e) {
            System.out.println("CP-011 " + e);
        }
        System.out.println("CP-012 " + f.builder().setQuoteMode(QuoteMode.NONE).setEscape('\\').get().format("a,b"));
        StringWriter c = new StringWriter();
        try (CSVPrinter p = new CSVPrinter(c, f.builder().setCommentMarker('#').get())) {
            p.printComment("line one\nline two");
        }
        System.out.println("CP-013\n" + c);
        long start = System.nanoTime();
        StringWriter w = new StringWriter();
        try (CSVPrinter p = new CSVPrinter(w, f)) {
            for (int i = 0; i < 100000; i++) {
                p.printRecord(i, "name" + i, "a,b");
            }
        }
        try (CSVParser parser = CSVParser.parse(w.toString(), f)) {
            System.out.println("CP-014 rows=" + parser.getRecords().size() + " ms=" + (System.nanoTime() - start) / 1000000);
        }
    }
}
