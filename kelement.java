import java.util.Scanner;
public class kelement{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String str = sc.nextLine();
        System.out.print("Enter the substring : ");
        String str1 = sc.nextLine();
        StringBuilder output = new StringBuilder();
        for (char ch : str.toCharArray()) {
            if (str1.indexOf(ch) == -1) {
                output.append(ch);
            }
        }
        System.out.println("Output: " + output.toString());
    }
}
