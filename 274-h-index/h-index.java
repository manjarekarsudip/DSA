class Solution {
    public int hIndex(int[] citations) {
        // sorting the citations in ascending order
        Arrays.sort(citations);

        // finding h-index by linear search
        int n = citations.length;
        for(int i = 0; i<n; i++){
            if(citations[i]>=n-i){
                return n-i;
            }
        }
        return 0;
    }
}