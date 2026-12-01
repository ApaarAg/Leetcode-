class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashSet<Integer> set= new HashSet<>();
        HashMap<Integer,Integer> map= new HashMap<>();
        for(int n:arr){
            map.put(n,map.getOrDefault(n,0)+1);
        }
        for(int n:map.keySet()){
            if(set.contains(map.get(n))) return false;
            else set.add(map.get(n));
        }
        return true;
    }
}