
package String;

import java.util.Stack;

public class Smallest_No_from_Di_String {

    public static void main(String[] args) {

        String s = "IIIIDDII";

        System.out.println(Number(s));
    }

    public static String Number(String s) {

        int[] ans = new int[s.length() + 1];

        int count = 1;

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i <= s.length(); i++) {

            if (i == s.length() || s.charAt(i) == 'I') {

                ans[i] = count++;

                while (!st.empty()) {
                    ans[st.pop()] = count++;
                }

            } else {
                st.push(i);
            }
        }

        StringBuilder result = new StringBuilder();

        for (int num : ans) {
            result.append(num);
        }

        return result.toString();
    }
}
