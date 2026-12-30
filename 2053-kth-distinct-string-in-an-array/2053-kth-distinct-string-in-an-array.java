class Solution {
    public static String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map=new HashMap<>();
        for(String i:arr){
            if (!map.containsKey(i)) {
                map.put(i, 1);
            }
            else{
                map.put(i,2);
            }
        }
        int c=0;
        for (String i:arr){
            if (map.get(i)==1) c++;
            if (c==k) return i;
        }
        return "";
    }
}