// 1588 - Sum of All Odd Length Subarrays

class Solution1588 {
    public int sumOddLengthSubarrays(int[] arr) {

        int cnt = 0;
        
        for(int i = 1; i <= arr.length; i += 2){

            cnt += getSum(0, i - 1, arr , 0);
        }

        return cnt;
    }

    public int getSum(int start, int end, int[] arr, int cnt){

        if(end >= arr.length) return cnt;

        for(int i = start; i <= end; i++){
            cnt += arr[i];
        }

        return getSum(start + 1, end  + 1, arr, cnt);
    }
}