class Solution {
    public String getHint(String secret, String guess) {
        int arr[]=new int[10];
        int arr2[]=new int[10];
        int b=0;
        for(int i=0;i<secret.length();i++){
            if(secret.charAt(i)==guess.charAt(i)){
                b++;
            }
            arr[secret.charAt(i)-'0']++;
            arr2[guess.charAt(i)-'0']++;
        }
        int a=0;
        for(int i=0;i<=9;i++){
            a+=Math.min(arr[i],arr2[i]);
        }
        String ans=b+"A"+(a-b)+"B";
        return ans;
    }
}