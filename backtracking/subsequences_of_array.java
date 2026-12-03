package backtracking;
import java.util.*;
public class subsequences_of_array {
    public List<List<Integer>> print(int[] arr){
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ds = new ArrayList<>();
        solve(0,arr,ds,ans);
        return ans;
    }
    private void solve(int idx, int[] arr, List<Integer> ds, List<List<Integer>> ans){
        if(idx == arr.length){
            ans.add(new ArrayList<>(ds));
            return;
        }
        ds.add(arr[idx]);
        solve(idx+1,arr,ds,ans);
        ds.remove(ds.size()-1);
        solve(idx+1,arr,ds,ans);
    }
}
