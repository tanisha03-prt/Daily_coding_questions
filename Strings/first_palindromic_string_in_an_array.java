package Strings;

public class first_palindromic_string_in_an_array {
    public String firstPalindrome(String[] words) {
        String ans = "";
        for(int i=0; i<words.length; i++){
            if(isPalindrome(words[i])){
                ans += words[i];
                break;
            }
        }
        return ans;
    }
    private boolean isPalindrome(String s){
        int left = 0;
        int right = s.length() - 1;
        while(left < right){
            if(s.charAt(left) != s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
