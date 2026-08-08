import java.util.Scanner;

public class alternatenumber {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int nums;
        String news = "";
        nums = sc.nextInt();
        String str = String.valueOf(nums);
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < str.length(); i++) {
            if(i % 2 == 0){
               sb.append(str.charAt(i));
            }
        }
        String sco = sb.toString();
        int result  = Integer.parseInt(sco);
        System.out.println(result);
    }
}
