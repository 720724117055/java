import java.util.Arrays;
public class Nestedgrid{
    public static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }
    public static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }
    public static void main(String[] args) {
        Object[][] sheet1 = {
            {"Alice", 20, 95.5},
            {"Bob", 21, 90.0},
            {"Marks", new Object[]{80, 85, 90}}
        };
        Object[][] sheet2 = {
            {"Alice", 20, 95.5},
            {"Bob", 21, 90.0},
            {"Marks", new Object[]{80, 85, 90}}
        };
        boolean result = areSheetsEqual(sheet1, sheet2);
        System.out.println("Are both sheets equal? " + result);
        int digest1 = sheetDigest(sheet1);
        int digest2 = sheetDigest(sheet2);
        System.out.println("Sheet 1 Digest: " + digest1);
        System.out.println("Sheet 2 Digest: " + digest2);
        System.out.println("Are both digests equal? " + (digest1 == digest2));
    }
}
