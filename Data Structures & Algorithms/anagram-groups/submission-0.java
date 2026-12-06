class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
      HashMap<String,ArrayList<String>> map=new HashMap<>();
        for(String str: strs){
            char[] st=str.toCharArray();
            Arrays.sort(st);
            String key=new String(st);
            map.putIfAbsent(key,new ArrayList<>());
            map.get(key).add(str);
        }
        List<List<String>> result=new ArrayList<>(map.values());
        return result;
    }
}
