package ch11;

import java.util.Scanner;

interface MyFunction03<T> {
    T strUpper(T x);
}

public class Wk11_2025100687_전희호_Test02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("문자열을 입력하세요? ");
        String str = sc.nextLine();

        MyFunction03<String> f = (x) -> {
            return x.toUpperCase();
        };

        System.out.println("대문자 출력 : " + f.strUpper(str));

        sc.close();
    }
}
