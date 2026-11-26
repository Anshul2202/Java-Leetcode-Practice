// 1408 - String Matching in an Array

import java.util.*;

class Solution1408{
    public List<String> stringMatching(String[] words) {

        List<String> list = new ArrayList<>();
        
        for(int i = 0; i < words.length; i++){

            for(int j = 0; j < words.length; j++){

                if(words[j].contains(words[i])
                    && !words[i].equals(words[j])){
                    list.add(words[i]);
                    break;
                }
            }
        }

        return list;
    }
}