class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> freq = new LinkedHashMap<>();
        for(String s : arr){
            freq.put(s, freq.getOrDefault(s, 0) +1);
        }

        int i=0;
        for(String s : freq.keySet()){
            if(freq.get(s)==1){
                i++;
                if(i==k) return s;
            }        
        }
        return "";
    }
}