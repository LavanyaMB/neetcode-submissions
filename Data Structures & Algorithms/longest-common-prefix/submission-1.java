class Solution {
    public String longestCommonPrefix(String[] strs) {

        int min_length = strs[0].length();

        for(int i=0;i<strs.length;i++){
           min_length = Math.min(strs[i].length(),min_length) ;
        }

        for (int i = 0; i < min_length; i++){
            char c = strs[0].charAt(i);
            for (int j = 1; j < strs.length; j++){
                if(strs[j].charAt(i) != c){
                    return strs[0].substring(0, i);         
                }
            }
        }
        return strs[0].substring(0, min_length);
    }
}