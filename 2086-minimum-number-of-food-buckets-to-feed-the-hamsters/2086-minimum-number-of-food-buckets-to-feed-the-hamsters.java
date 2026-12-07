class Solution {
    public int minimumBuckets(String hamsters) {
        int count = 0;
        char[] arr = hamsters.toCharArray();

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 'H') {

                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }

                if (i + 1 < arr.length && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    count++;
                } 
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    count++;
                } 
                else {
                    return -1;
                }
            }
        }

        return count;
    }
}