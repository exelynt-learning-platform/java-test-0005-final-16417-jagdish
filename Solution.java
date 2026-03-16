import java.util.*;

class Solution {
    static ArrayList<Integer> subArraySum(int[] arr, int target) {
        ArrayList<Integer> result = new ArrayList<>();
        
        int start = 0;
        int currentSum = 0;
        
        for (int end = 0; end < arr.length; end++) {
            currentSum += arr[end];
            
            while (currentSum > target && start <= end) {
                currentSum -= arr[start];
                start++;
            }
            
            if (currentSum == target) {
                result.add(start + 1); // 1-based index
                result.add(end + 1);
                return result;
            }
        }
        
        result.add(-1);
        return result;
    }
public static void main (String args[]){
int arr[] = {1,2,3,4,5,6,7,9,8};
int target = 17;

System.out.println(subArraySum(arr,target));
}
}
