import java.util.*;
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder prefixSum=new StringBuilder();
        for(int i=0; i<words.length;i++){
          prefixSum.append(words[i]);
          if(prefixSum.length()>s.length()){return false;}
          if(prefixSum.toString().equals(s)){
            return true;
          }

        }
       return false;

        
    }
}