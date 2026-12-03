package backtracking;

import java.util.ArrayList;

public class generate_all_binary_strings {
    public ArrayList<String> binstr(int n) {
        ArrayList<String> ans = new ArrayList<>();
        solve("",n,ans);
        return ans;
    }
    private void solve(String str, int n, ArrayList<String> ans){
        if(str.length() == n){
            ans.add(str);
            return;
        }
        solve(str + '0',n,ans);
        solve(str + '1',n,ans);
    }
}
