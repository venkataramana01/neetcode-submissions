class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> container=new HashMap<>();
        for(int i=0;i<s.length();i++){
            container.put(s.charAt(i),container.getOrDefault(s.charAt(i),0)+1);
        }
        for(int i=0;i<t.length();i++){
            if(container.containsKey(t.charAt(i))){
                if(container.get(t.charAt(i))==1){
                    container.remove(t.charAt(i));
                }else{
                    container.put(t.charAt(i),container.get(t.charAt(i))-1);
                }
            }else{
                return false;
            }
        }
        return container.size()==0?true:false;
    }
}
