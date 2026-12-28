class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n = bulbs.size();
        List<Integer> res = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        for(int ele : bulbs) {
            if(! set.contains(ele)) {
                set.add(ele);
            }
            else {
                set.remove(ele);
            }
        }
        for(int x : set) {
            res.add(x);
        }
        Collections.sort(res);
        return res;
    }
}