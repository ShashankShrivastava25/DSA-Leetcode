
class Solution {
    public int totalFruit(int[] fruits) {

        int arr[] = new int[fruits.length];
        int count = 0;

        int low = 0;
        int high = 0;
        int maxLen = 0;

        while(high < fruits.length) {

            arr[fruits[high]]++;

            if(arr[fruits[high]] == 1) {
                count++;
            }

            while(count > 2) {

                arr[fruits[low]]--;

                if(arr[fruits[low]] == 0) {
                    count--;
                }

                low++;
            }

            maxLen = Math.max(maxLen, high-low+1);

            high++;
        }

        return maxLen;
    }
}
