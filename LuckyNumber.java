import java.util.Random;
import java.util.Scanner;

public class LuckyNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("🎲 欢迎使用幸运数字生成器");
        System.out.println("✨ 为你带来好运的数字");

        while (true) {
            System.out.println("\n=== 菜单 ===");
            System.out.println("1. 生成幸运数字");
            System.out.println("2. 查看今日运势");
            System.out.println("3. 生成幸运颜色");
            System.out.println("4. 退出");
            System.out.print("请选择: ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                int luckyNumber = random.nextInt(100) + 1;
                System.out.println("🎯 你的幸运数字是: " + luckyNumber);

            } else if (choice.equals("2")) {
                String[] fortunes = {"大吉", "中吉", "小吉", "平"};
                String fortune = fortunes[random.nextInt(fortunes.length)];
                System.out.println("📜 今日运势: " + fortune);

            } else if (choice.equals("3")) {
                // 新增功能：幸运颜色
                String[] colors = {"红色", "蓝色", "绿色", "金色", "紫色", "橙色"};
                String luckyColor = colors[random.nextInt(colors.length)];
                System.out.println("🎨 你的幸运颜色是: " + luckyColor);

            } else if (choice.equals("4")) {
                System.out.println("👋 再见，祝你好运！");
                break;

            } else {
                System.out.println("❌ 请输入1-4的数字");
            }
        }
        scanner.close();
    }
}