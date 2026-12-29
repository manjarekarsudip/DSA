class Solution {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int[] papers = new int[n + 1];

        // counting papers for each citation number
        for (int c : citations) {
            if (c > n) {
                papers[n]++;
            } else {
                papers[c]++;
            }
        }
        // finding the h-index
        int count = 0;
        for (int i = n; i >= 0; i--) {
            count = count + papers[i];
            if (count >= i) {
                return i;
            }
        }
        return 0;
    }
}