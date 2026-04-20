import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Bài tập tính toán chỉ số BMI");
        System.out.print("Nhập vào số cân nặng: ");
        float weight = Float.parseFloat(sc.nextLine());

        System.out.print("Nhập vào số chiều cao: ");
        float height = Float.parseFloat(sc.nextLine());

        System.out.printf("Chỉ số BMI = %.2f", weight/(height*height));

        sc.close();
    }
}
