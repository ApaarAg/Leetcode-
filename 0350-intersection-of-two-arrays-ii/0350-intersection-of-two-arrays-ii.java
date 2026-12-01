class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        List<Integer> list= new ArrayList<>();
        List<Integer> list2= new ArrayList<>();
        for(int n:nums1)list.add(n);
        for(int n:nums2){
            if(list.contains(n)){
                list2.add(n);
                list.remove(Integer.valueOf(n));
            }
        }
        return list2.stream().mapToInt(Integer::intValue).toArray();
    }
}