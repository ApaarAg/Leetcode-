class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> arr=new ArrayList<>();
        HashMap<Integer,Integer> map= new HashMap<>();
        for(int n:nums){
            map.put(n,map.getOrDefault(n,0)+1);
        }
        for(int n: map.keySet()){
            if(map.get(n)==2){
                arr.add(n);
            }
        }
        return arr;
    }
}