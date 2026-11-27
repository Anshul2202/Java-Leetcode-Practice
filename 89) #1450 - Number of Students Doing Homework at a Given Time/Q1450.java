// 1450 - Number of Students Doing Homework at a Given Time

class Solution1450 {
    public int busyStudent(int[] startTime, int[] endTime, int queryTime) {

        int cnt = 0;
        
        for(int i = 0; i < startTime.length; i++){

            if(queryTime <= endTime[i] && queryTime >= startTime[i]) cnt++;
        }

        return cnt;
    }
}