package array2;

public class Age {
    public static void main(String[] args) {
        int ages[] = {20, 22, 18, 35, 48, 26, 87, 70};

        float avg, sum = 0;
        int length = ages.length;
        int lowestAge = ages[0];
        int largeAge = ages[0];

        for (int age : ages) {
            if (lowestAge > age) {
                lowestAge = age;
            }
        }

        for (int age : ages) {
            if(largeAge < age){
                largeAge = age;
            }
        }

        System.out.println("The largest age :" + largeAge);
        System.out.println("Length" + length);
        System.out.println("The lowest age in the array is: " + lowestAge);
    }
}
