class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
    Map<String,List<String>> map=new HashMap<>();
    for(String temp:strs){
        char ch[]=temp.toCharArray();
        Arrays.sort(ch);
        String s=new String(ch);
        if(!map.containsKey(s)){
            map.put(s,new ArrayList<>());
        }
        map.get(s).add(temp);
        } 
        return new ArrayList<>(map.values());
    }
}
