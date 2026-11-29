package backtracking;

import java.util.ArrayList;

public class print_all_subsequences {
    public static void findSubsequences(int idx, String str, String current, ArrayList<String> ans) {
        // 1. Base Case: Saare characters check ho gaye
        if (idx == str.length()) {
            ans.add(current);
            return;
        }

        // Choice 1: TAKE (Current character ko include karo)
        findSubsequences(idx + 1, str, current + str.charAt(idx), ans);

        // Choice 2: NOT TAKE (Current character ko skip karo)
        findSubsequences(idx + 1, str, current, ans);
    }

    public static void main(String[] args) {
        String str = "abc";
        ArrayList<String> ans = new ArrayList<>();

        findSubsequences(0, str, "", ans);

        System.out.println("All Subsequences: " + ans);
    }
}
