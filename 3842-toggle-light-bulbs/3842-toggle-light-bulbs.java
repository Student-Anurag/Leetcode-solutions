class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n = bulbs.size();
        List<Integer> res = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        for(int i=0; i<n; i++) {
            if(! set.contains(bulbs.get(i))) {
                set.add(bulbs.get(i));
            }
            else {
                set.remove(bulbs.get(i));
            }
        }
        for(int x : set) {
            res.add(x);
        }
        Collections.sort(res);
        return res;
    }
}