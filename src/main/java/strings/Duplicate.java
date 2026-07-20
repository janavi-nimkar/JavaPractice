package strings;

public class Duplicate {
    public static void main(String args[]){
        String str="Janavi";
        String str1="";
        int cnt=0;
        char[] st = str.toCharArray();

        for(int i=0;i<str.length();i++){
            for(int j=i+1;j<str.length();i++){
                if(st[i]==st[j])
                    System.out.println(st[j]);
                  cnt++;
                }
            }
        }

    }
