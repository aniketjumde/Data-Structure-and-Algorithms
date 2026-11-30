class Solution {
    int missingNum(int arr[]) {

        long n = arr.length;

        long total = (n + 1) * (n + 2) / 2;

        long sum = 0;

        for (int num : arr) {
            sum += num;
        }

        return (int)(total - sum);
    }
}