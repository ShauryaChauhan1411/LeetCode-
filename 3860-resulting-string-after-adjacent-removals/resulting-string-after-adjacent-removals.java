class Solution {
    public String resultingString(String s) {
        char arr[]=new char[s.length()];
        int top=-1;
        for(int i=0;i<s.length();i++)
        {
            if(top==-1){
                arr[++top]=s.charAt(i);
            }
            else if(Math.abs(arr[top]-s.charAt(i))==1||Math.abs(arr[top]-s.charAt(i))==25){
                top--;
            }
            else{
                arr[++top]=s.charAt(i);
            }
        }
        String ans=new String(arr,0,top+1);
        return ans;
    }
}