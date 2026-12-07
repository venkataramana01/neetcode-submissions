class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> container=new HashMap<>();
        for(int i:nums){
            container.put(i,container.getOrDefault(i,0)+1);
        }
        List<Integer>[] bucket=new ArrayList[nums.length+1];
        for(int key: container.keySet()){
            int frequency=container.get(key);
            if(bucket[frequency]==null){
                bucket[frequency]=new ArrayList<>();
            }
            bucket[frequency].add(key);
        }
        int[] result=new int[k];
        int index=0;
        for(int i=bucket.length-1;i>=1;i--){
            if(bucket[i]!=null){
                for (int num : bucket[i]) {
                    result[index++] = num;
                if (index == k) {
                        return result;
                    }
                }
            }
        }
        return result;
    }
}
