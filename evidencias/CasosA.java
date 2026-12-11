import java.io.StringReader;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.apache.commons.csv.DuplicateHeaderMode;

public class CasosA {

    private static CSVRecord first(final String input, final CSVFormat format) throws Exception {
        try (CSVParser parser = CSVParser.parse(input, format)) {
            return parser.iterator().next();
        }
    }

    public static void main(final String[] args) throws Exception {
        final CSVFormat ab = CSVFormat.DEFAULT.builder().setHeader("A", "B").get();

        // CP-002: columna que no existe en el encabezado
        final CSVRecord r2 = first("x,y", ab);
        System.out.println("CP-002 isSet(\"C\")=" + r2.isSet("C") + " isMapped(\"C\")=" + r2.isMapped("C"));
        try {
            r2.get("C");
            System.out.println("CP-002 get(\"C\") sin excepcion");
        } catch (final IllegalArgumentException e) {
            System.out.println("CP-002 get(\"C\") -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        // CP-003: registro con menos valores que encabezados
        final CSVRecord r3 = first("x", ab);
        System.out.println("CP-003 size=" + r3.size() + " isConsistent=" + r3.isConsistent() + " isSet(\"B\")=" + r3.isSet("B") + " isSet(1)=" + r3.isSet(1));
        try {
            r3.get("B");
            System.out.println("CP-003 get(\"B\") sin excepcion");
        } catch (final IllegalArgumentException e) {
            System.out.println("CP-003 get(\"B\") -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        // CP-004: encabezados duplicados con DuplicateHeaderMode.DISALLOW
        final CSVFormat dup = CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW).get();
        try (CSVParser parser = CSVParser.parse("A,A\n1,2", dup)) {
            System.out.println("CP-004 sin excepcion: " + parser.getHeaderNames());
        } catch (final IllegalArgumentException e) {
            System.out.println("CP-004 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        // CP-005: comilla sin cerrar (entrada mal formada)
        try (CSVParser parser = CSVParser.parse("a,\"bc\nd,e", CSVFormat.DEFAULT)) {
            System.out.println("CP-005 sin excepcion: " + parser.getRecords());
        } catch (final Exception e) {
            final Throwable cause = e.getCause() != null ? e.getCause() : e;
            System.out.println("CP-005 -> " + e.getClass().getSimpleName() + " / " + cause.getClass().getSimpleName() + ": " + cause.getMessage());
        }

        // CP-006 (seguridad): inyeccion de formulas CSV
        final String payload = "=HYPERLINK(\"http://evil.example\",\"Click\")";
        final CSVRecord r6 = first(CSVFormat.DEFAULT.format(payload, "1"), CSVFormat.DEFAULT);
        System.out.println("CP-006 escrito=" + CSVFormat.DEFAULT.format(payload, "1"));
        System.out.println("CP-006 leido=" + r6.get(0) + " sinSanitizar=" + payload.equals(r6.get(0)));

        // CP-007 (seguridad/robustez): campo de 10 MB
        final StringBuilder big = new StringBuilder(10 * 1024 * 1024 + 8);
        for (int i = 0; i < 10 * 1024 * 1024; i++) {
            big.append('x');
        }
        final Runtime rt = Runtime.getRuntime();
        System.gc();
        final long memBefore = rt.totalMemory() - rt.freeMemory();
        final long start = System.nanoTime();
        try (CSVParser parser = CSVParser.parse(new StringReader(big + ",fin"), CSVFormat.DEFAULT)) {
            final CSVRecord r7 = parser.iterator().next();
            final long ms = (System.nanoTime() - start) / 1_000_000;
            final long memMb = (rt.totalMemory() - rt.freeMemory() - memBefore) / (1024 * 1024);
            System.out.println("CP-007 len=" + r7.get(0).length() + " ultimo=" + r7.get(1) + " ms=" + ms + " memDeltaMB~" + memMb + " maxHeapMB=" + rt.maxMemory() / (1024 * 1024));
        }
    }
}
