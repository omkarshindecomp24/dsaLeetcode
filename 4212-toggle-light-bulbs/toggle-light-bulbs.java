class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] arr=new boolean[101];
        List<Integer> l=new ArrayList<>();
        for(int i=0;i<bulbs.size();i++){
             int k=bulbs.get(i);
             arr[k]=!arr[k];
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i])l.add(i);
        }
        return l;
    }
}