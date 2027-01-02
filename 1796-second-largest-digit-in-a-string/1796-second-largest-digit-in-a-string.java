class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> set = new HashSet<>();
        for(int i =0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                set.add(s.charAt(i)-'0');
            }
        }
        int max = -1;
        int secondMax = -1;
        for(int num : set){
            if(num > max){
                secondMax = max;
                max = num;
            }
            else if(num > secondMax && num < max){
                secondMax = num;
            }
        }
        return secondMax;
    }
}