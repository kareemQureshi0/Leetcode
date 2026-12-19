
public class PrefixArray 
{
    public static void main(String[] args)
    {
        String[] words = {"i","love","leetcode","apples"};   
        String s = "iloveleet";
        String l = "";
        for(int i =0; i<words.length;i++)
        {
            l=l+words[i];
            if(l.equals(s))
            {
               break;       
            }       
        }
    }   
}
