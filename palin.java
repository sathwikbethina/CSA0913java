public class palin {
    public static void main(String args[])
    {
        String n="121";
        String r="";
        for(int i=n.length()-1;i>=0;i--)
        {
            r=r+n.charAt(i);
        }


        if(n.equals(r))
        {
            System.out.println("palindrome");
        }
        else{
            System.out.println("not a palindrome");
        }
    }
}
