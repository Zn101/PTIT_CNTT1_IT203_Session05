package ra.edu;

import java.util.Scanner;
import java.util.HashSet;

public class MainMenu {

    public static void twoSum(int[] arr, int target) {
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println("Tìm thấy: i = " + i + ", j = " + j);
                    found = true;
                    return;
                }
            }
        }
        if (!found) System.out.println("Không tìm thấy cặp số nào.");
    }

    public static void moveZeroes(int[] arr) {
        int pos = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                int temp = arr[pos];
                arr[pos] = arr[i];
                arr[i] = temp;
                pos++;
            }
        }
        System.out.println("Mảng sau khi dồn 0:");
        for (int x : arr) System.out.print(x + " ");
        System.out.println();
    }

    public static boolean validPalindrome(String s) {
        s = s.replaceAll("[^a-zA-Z]", "").toLowerCase();
        int l = 0, r = s.length() - 1;
        while (l < r) {
            if (s.charAt(l) != s.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }

    public static String reverseWords(String s) {
        s = s.trim().replaceAll("\\s+", " ");
        String[] words = s.split(" ");
        StringBuilder sb = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            sb.append(words[i]);
            if (i != 0) sb.append(" ");
        }
        return sb.toString();
    }

    public static boolean happyNumber(int n) {
        HashSet<Integer> seen = new HashSet<>();
        while (n != 1 && !seen.contains(n)) {
            seen.add(n);
            int sum = 0;
            while (n > 0) {
                int digit = n % 10;
                sum += digit * digit;
                n /= 10;
            }
            n = sum;
        }
        return n == 1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("========= MENU =========");
            System.out.println("1. Two Sum");
            System.out.println("2. Move Zeroes");
            System.out.println("3. Valid Palindrome");
            System.out.println("4. Reverse Words");
            System.out.println("5. Happy Number");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Nhập số phần tử mảng: ");
                    int n1 = sc.nextInt();
                    int[] arr1 = new int[n1];
                    for (int i = 0; i < n1; i++) {
                        System.out.print("arr[" + i + "] = ");
                        arr1[i] = sc.nextInt();
                    }
                    System.out.print("Nhập target: ");
                    int target = sc.nextInt();
                    twoSum(arr1, target);
                    break;

                case 2:
                    System.out.print("Nhập số phần tử mảng: ");
                    int n2 = sc.nextInt();
                    int[] arr2 = new int[n2];
                    for (int i = 0; i < n2; i++) {
                        System.out.print("arr[" + i + "] = ");
                        arr2[i] = sc.nextInt();
                    }
                    moveZeroes(arr2);
                    break;

                case 3:
                    System.out.print("Nhập câu cần kiểm tra: ");
                    String s3 = sc.nextLine();
                    System.out.println(validPalindrome(s3));
                    break;

                case 4:
                    System.out.print("Nhập chuỗi: ");
                    String s4 = sc.nextLine();
                    System.out.println(reverseWords(s4));
                    break;

                case 5:
                    System.out.print("Nhập số n: ");
                    int num = sc.nextInt();
                    System.out.println(happyNumber(num));
                    break;

                case 0:
                    System.out.println("Kết thúc chương trình.");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }

        } while (choice != 0);

        sc.close();
    }
}
