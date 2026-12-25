class Solution {
    public boolean isAnagram(String s, String t) {
            //1. check the length of 2 given String
            if(s.length() != t.length()){
                return false;
            }

            //2.Frequency Count
            int counter[] = new int[26];
            for(int i=0;i<s.length();i++){
                counter[s.charAt(i) - 'a']++;
                counter[t.charAt(i) - 'a']--;
            }

            //3. Verify counts return zero
            for(int count :counter){
                if(count != 0){
                    return false;
                }
            }

return true;
    }
}
