package backtracking;
import java.util.*;
public class print_all_subsequences_whose_sum_is_k {
    public List<List<Integer>> sub(int[] arr, int k){
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        solve(0,curr,0,arr,k,ans);
        return ans;
    }
    private void solve(int idx, List<Integer> curr, int sum, int[] arr, int k, List<List<Integer>> ans){
        if(idx == arr.length){
            if(sum == k){
            ans.add(new ArrayList<>(curr));
            return;
            }
        }
        curr.add(arr[idx]);
        solve(idx+1,curr,sum + arr[idx],arr,k,ans);
        curr.remove(curr.size()-1);
        solve(idx+1,curr,sum,arr,k,ans);
    }
}
