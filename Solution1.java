class Solution1 {
int arr[] = {1,2,3,5};

public static void main(String args[]){
Solution s = new Solution();
s.missingNumber(result);

}
    int missingNumber(int arr) {
        int n = arr.length + 1;

        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;

        for (int num : arr) {
            actualSum += num;
        }

        return expected Sum - actualSum;
       
    }
}
