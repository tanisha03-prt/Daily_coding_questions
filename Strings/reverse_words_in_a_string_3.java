package Strings;

public class reverse_words_in_a_string_3 {
    public String reverseWords(String s) {
        String str = "";
        String[] words = s.trim().split("\\s+");
        for(int i=0; i<words.length; i++){
            StringBuilder sb = new StringBuilder(words[i]);
            str += sb.reverse().toString();
            if(i < words.length-1){
                str += " ";
            }
        }
        return str;
    }
}
