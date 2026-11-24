//941 - Valid Mountain Array

class Solution941 {
    public boolean validMountainArray(int[] arr) {

        if(arr.length < 3) return false;

        boolean isIncr = true;
        
        for(int i = 1; i < arr.length; i++){

            if(arr[i] == arr[i - 1]) return false;

            if(arr[i] < arr[i - 1]) isIncr = false;

            if(arr[i] < arr[i - 1] && isIncr) return false;
            else if(arr[i] > arr[i - 1] && !isIncr) return false;

            if(i == arr.length - 1 && isIncr) return false;

            if(i == 1 && !isIncr) return false;

        }

        return true;
    }
}