class Solution {
    public String kthDistinct(String[] arr, int k) {

        int n = arr.length;
        int[] count = new int[n];

        // Count frequency of every element
        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                if (arr[i].equals(arr[j])) {
                    count[i]++;
                }
            }
        }

        // Find kth distinct string
        int distinct = 0;

        for (int i = 0; i < n; i++) {

            if (count[i] == 1) {
                distinct++;
            }

            if (distinct == k) {
                return arr[i];
            }
        }

        return "";
    }
}