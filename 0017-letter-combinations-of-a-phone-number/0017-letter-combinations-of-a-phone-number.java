
import java.util.*;

class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();

        if (digits == null || digits.isEmpty()) {
            return result;
        }

        String[] keypad = {
            "", "", "abc", "def", "ghi", "jkl",
            "mno", "pqrs", "tuv", "wxyz"
        };

        StringBuilder curr = new StringBuilder();

        backtrack(0, digits, keypad, curr, result);

        return result;
    }

    private void backtrack(
        int index,
        String digits,
        String[] keypad,
        StringBuilder curr,
        List<String> result
    ) {
        // All digits have been processed
        if (index == digits.length()) {
            result.add(curr.toString());
            return;
        }

        // Get letters corresponding to the current digit
        int digit = digits.charAt(index) - '0';
        String letters = keypad[digit];

        for (int i = 0; i < letters.length(); i++) {
            // Choose a letter
            curr.append(letters.charAt(i));

            // Explore the next digit
            backtrack(index + 1, digits, keypad, curr, result);

            // Undo the choice
            curr.deleteCharAt(curr.length() - 1);
        }
    }
}
