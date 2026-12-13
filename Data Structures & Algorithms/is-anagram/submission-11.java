class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        Map<Character,Integer> map=new HashMap<>();
        for(char temp:s.toCharArray()){
            map.put(temp,map.getOrDefault(temp,0)+1);
        }
        for(char temp:t.toCharArray()){
            map.put(temp,map.getOrDefault(temp,0)-1);
        }
        for(char temp:s.toCharArray()){
            if(map.get(temp)!=0){
                return false;
            }
        }
        for(char temp:t.toCharArray()){
            if(map.get(temp)!=0){
                return false;
            }
        }
        return true;
    }
}
