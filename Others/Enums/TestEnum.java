enum Color {
    RED, GREEN, BLUE;
}

public class TestEnum {
    public static void main(String[] args) {
        // Access enum constant
        Color c = Color.GREEN;
        System.out.println(c);  // prints GREEN

        // Get index (ordinal)
        System.out.println(Color.RED.ordinal());   // 0
        System.out.println(Color.GREEN.ordinal()); // 1
        System.out.println(Color.BLUE.ordinal());  // 2

        // Get enum by index (via values())
        Color[] colors = Color.values();
        System.out.println(colors[0]); // RED
        System.out.println(colors[1]); // GREEN
        System.out.println(colors[2]); // BLUE
    }
}
