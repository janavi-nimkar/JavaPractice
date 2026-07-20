package strings;

class Strings12{
    public static void main(String args[]) {
        String str = "janavi";
        int count = 0;
        System.out.println(str);
        char[] str2 = str.toCharArray();
        for (int i = 0; i < str.length(); i++) {
            for (int j=i + 1; j < str.length();j++){
                if (str2[i] == str2[j]) {
                    System.out.println("Duplicates character:"+str2[j]);
                    count++;
                    break;
                }
            }

        }


    }
    }

//public class String12 {
//    public static void main(String argu[]) {
//        String str = "beautiful sea";
//        char[] carray = str.toCharArray();
//        System.out.println("The string is: " + str);
//        System.out.print("Duplicate Characters in above string are: ");
//        // nested for loop to print duplicate characters
//        for (int i = 0; i < str.length(); i++) {
//            for (int j = i + 1; j < str.length(); j++) {
//                if (carray[i] == carray[j]) {
//                    System.out.print(carray[j] + " ");
//                    break;
//                }
//            }
//        }
//    }
//}