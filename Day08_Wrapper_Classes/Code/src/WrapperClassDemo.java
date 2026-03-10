/**
 * Day 08 - Wrapper Classes in Java
 * Demonstrates: autoboxing, unboxing, conversions, utility methods
 */
import java.util.ArrayList;
import java.util.List;

public class WrapperClassDemo {

    public static void main(String[] args) {

        // ── Autoboxing (primitive → wrapper) ─────────────────
        System.out.println("=== Autoboxing ===");
        int primitiveInt = 42;
        Integer wrappedInt = primitiveInt;  // autoboxing
        System.out.println("Primitive: " + primitiveInt + " | Wrapped: " + wrappedInt);

        double primitiveDouble = 3.14;
        Double wrappedDouble = primitiveDouble;
        System.out.println("Primitive: " + primitiveDouble + " | Wrapped: " + wrappedDouble);

        // ── Unboxing (wrapper → primitive) ───────────────────
        System.out.println("
=== Unboxing ===");
        Integer boxed = 100;
        int unboxed = boxed;  // unboxing
        System.out.println("Boxed: " + boxed + " | Unboxed: " + unboxed);
        System.out.println("Arithmetic with boxed: " + (boxed + 50));  // auto-unbox

        // ── Parse methods (String → primitive) ───────────────
        System.out.println("
=== Parsing ===");
        int    parsed1 = Integer.parseInt("123");
        double parsed2 = Double.parseDouble("45.67");
        boolean parsed3 = Boolean.parseBoolean("true");
        System.out.println("parseInt("123")          : " + parsed1);
        System.out.println("parseDouble("45.67")     : " + parsed2);
        System.out.println("parseBoolean("true")     : " + parsed3);

        // ── valueOf (String/primitive → wrapper) ─────────────
        Integer i1 = Integer.valueOf(200);
        Integer i2 = Integer.valueOf("200");
        System.out.println("
valueOf(200) == valueOf("200"): " + i1.equals(i2));

        // ── toString ──────────────────────────────────────────
        System.out.println("
=== toString ===");
        System.out.println("Integer.toString(255, 16)  : " + Integer.toString(255, 16));  // hex
        System.out.println("Integer.toBinaryString(10) : " + Integer.toBinaryString(10));
        System.out.println("Integer.toHexString(255)   : " + Integer.toHexString(255));

        // ── Constants ─────────────────────────────────────────
        System.out.println("
=== Constants ===");
        System.out.println("Integer.MAX_VALUE : " + Integer.MAX_VALUE);
        System.out.println("Integer.MIN_VALUE : " + Integer.MIN_VALUE);
        System.out.println("Double.MAX_VALUE  : " + Double.MAX_VALUE);

        // ── Wrapper in Collections ────────────────────────────
        System.out.println("
=== Wrappers in Collections ===");
        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);   // autoboxing happens here
        numbers.add(20);
        numbers.add(30);
        int sum = 0;
        for (int n : numbers) {  // unboxing happens here
            sum += n;
        }
        System.out.println("List: " + numbers + " | Sum: " + sum);

        // ── Null in wrapper vs primitive ──────────────────────
        System.out.println("
=== Null Handling ===");
        Integer nullableInt = null;
        System.out.println("Nullable Integer: " + nullableInt);
        try {
            int fail = nullableInt;  // NullPointerException on unboxing null
        } catch (NullPointerException e) {
            System.out.println("NullPointerException when unboxing null Integer.");
        }
    }
}
