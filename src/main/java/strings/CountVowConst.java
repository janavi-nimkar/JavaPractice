package strings;

public class CountVowConst {
    public static void main(String[] args) {
        int vcount=0,cCount=0;
        String str="Hello Miss Janavi Nimkar Welcome";
        str=str.toLowerCase();

        for(int i=0;i<str.length();i++){
            if(str.charAt(i)=='a'||str.charAt(i)=='e'||str.charAt(i)=='i'||str.charAt(i)=='o'){
            vcount=vcount +1;
            }
            else{
                cCount=cCount+1;
                }
            }

        System.out.println(vcount);
        System.out.println(cCount);
        System.out.println(str.length());
        System.out.println(str);
    }
}