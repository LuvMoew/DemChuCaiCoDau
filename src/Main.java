import java.util.Scanner;

public class Main {
    public static int DemChuCaiCoDau(String input) {
        int count = 0;
        int i = 0;

        while (i < input.length()) {
            if (i + 1 < input.length()) {
                String pair = input.substring(i, i + 2);
                if (pair.equals("aw") || pair.equals("aa") || pair.equals("dd") ||
                        pair.equals("ee") || pair.equals("oo") || pair.equals("ow")) {
                    count++;
                    i += 2;
                    continue;
                }
            }
            if (input.charAt(i) == 'w') {
                count++;
            }
            i++;
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập chuỗi cần kiểm tra: ");
        String input = sc.nextLine();

        int result = DemChuCaiCoDau(input);
        System.out.println("Số chữ cái có dấu (TELEX): " + result);
    }
}
