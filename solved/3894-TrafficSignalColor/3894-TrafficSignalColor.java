// Last updated: 27/12/2026, 13:01:25
1class Solution {
2    public String trafficSignal(int timer) {
3        
4
5        if(timer==0){
6            return "Green";
7        }
8       // timer=timer%90;
9
10        if(timer==30){
11            return "Orange";
12        }
13        if(timer>30&& timer<=90) return "Red";
14        else return "Invalid";
15        
16    }
17}