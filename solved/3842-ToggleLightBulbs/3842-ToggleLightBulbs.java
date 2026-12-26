// Last updated: 26/12/2026, 12:29:39
1class Solution {
2    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
3
4        Set<Integer> set = new TreeSet<>();
5
6        for (int el : bulbs) {
7            if (set.contains(el)) {
8                set.remove(el);  
9            } else {
10                set.add(el);      
11            }
12        }
13
14        List<Integer> result = new ArrayList<>(set);
15        
16        return result;
17    }
18}
19