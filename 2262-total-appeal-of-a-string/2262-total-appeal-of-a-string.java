class Solution {
    public long appealSum(String s) {
        long total = 0;
        int[] array = new int[26];
        Arrays.fill(array, -1);
        int n =s.length();
        for(int i = 0; i<n;i++){
            char c =s.charAt(i);
            c-='a';
            long left = i - (array[c]);
            long right = n-i ;
            total+=left*right;
            array[c]=i;

        }

        return total;


    }
}