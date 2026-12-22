package String.Stringbuilder;

public class DemoStringBuilder {
    static void main() {
        StringBuilder sb3 =new StringBuilder("Manowar"); //16+capacity
        IO.println(sb3.capacity());

        String s=sb3.toString(); // builder to string

        StringBuilder sb1=new StringBuilder(s);
        StringBuilder sb = new StringBuilder("HelloWorld");

        sb.append(" Java");           // Add at end
        sb.insert(5, " ");            // Insert at index
        sb.delete(5, 6);              // Delete range
        sb.deleteCharAt(0);           // Delete one character
        sb.replace(0, 4, "Hi");       // Replace range
        sb.setCharAt(0, 'Y');         // Replace character
        sb.reverse();                 // Reverse
        sb.charAt(0);                 // Get character
        sb.length();                  // Current length
        sb.capacity();                // Current capacity
        sb.setLength(5);              // Change length


        String s4 = "Manowar";
        StringBuilder sb5 = new StringBuilder(s);
        System.out.println(sb5.reverse()); // rawonaM

    }
}
