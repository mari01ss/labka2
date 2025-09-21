import java.util.Scanner;
// 1 тапсырма
// Екі санның минимумын табу Бағдарлама екі санды қабылдап, олардың кішісін шығару керек (if шартын қолдану).


//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Бірінші санды енгіз: ");
//        int a = sc.nextInt();
//        System.out.print("Екінші санды енгіз: ");
//        int b = sc.nextInt();
//
//        if (a < b)
//            System.out.println("Кіші сан: " + a);
//        else
//            System.out.println("Кіші сан: " + b);
//    }
//}
// 2 тапсырма
// Жұп немесе тақ Пайдаланушы сан енгізеді. Сол санның жұп немесе тақ екенін анықтап, хабарлама шығару.

//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Сан енгіз: ");
//        int n = sc.nextInt();
//
//        if (n % 2 == 0)
//            System.out.println("Жұп сан");
//        else
//            System.out.println("Тақ сан");
//    }
//}
// 3 тапсырма
// 1-ден N-ге дейінгі сандардың қосындысы Пайдаланушы N санын енгізеді. Цикл арқылы
// 1-ден N-ге дейінгі сандардың қосындысын табу.


//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("N енгіз: ");
//        int n = sc.nextInt();
//        int sum = 0;
//
//        for (int i = 1; i <= n; i++) {
//            sum += i;
//        }
//        System.out.println("Қосынды: " + sum);
//    }
//}
// 4 тапсырма Көбейту кестесі Берілген N саны үшін 1-ден 10-ға дейін көбейту кестесін шығару.

//public class Main{
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("N енгіз: ");
//        int n = sc.nextInt();
//
//        for (int i = 1; i <= 10; i++) {
//            System.out.println(n + " * " + i + " = " + (n * i));
//        }
//    }
//}

// 5 тапсырма Факториалды табу Пайдаланушы N санын енгізеді. Цикл арқылы N санының факториалын табу.


//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("N енгіз: ");
//        int n = sc.nextInt();
//        long fact = 1;
//
//        for (int i = 1; i <= n; i++) {
//            fact *= i;
//        }
//        System.out.println("Факториал: " + fact);
//    }
//}

// 6 тапсырма Дауысты әріптердің саны Пайдаланушы жол енгізеді. Жолда неше дауысты әріп бар екенін санау.

//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Жол енгіз: ");
//        String str = sc.nextLine().toLowerCase();
//        int count = 0;
//
//        for (char c : str.toCharArray()) {
//            if ("aeiouаеёиоуыэюя".indexOf(c) != -1) {
//                count++;
//            }
//        }
//        System.out.println("Дауысты әріп саны: " + count);
//    }
//}

// 7 тапсырма Жолды кері шығару Бағдарлама енгізілген жолды керісінше шығару керек

//public class Main{
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Жол енгіз: ");
//        String str = sc.nextLine();
//
//        String reversed = new StringBuilder(str).reverse().toString();
//        System.out.println("Кері жол: " + reversed);
//    }
//}

// 8 тапсырма Массивтегі максимумды табу Пайдаланушы массивтегі сандарды (мысалы, бос орын арқылы) енгізеді.
// Сол массивтегі ең үлкен санды табу.
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Массив элементтерін енгіз : ");
//        String[] parts = sc.nextLine().split(" ");
//        int[] arr = new int[parts.length];
//
//        for (int i = 0; i < parts.length; i++) {
//            arr[i] = Integer.parseInt(parts[i]);
//        }
//
//        int max = arr[0];
//        for (int n : arr) {
//            if (n > max) max = n;
//        }
//        System.out.println("Максимум: " + max);
//    }
//}

// 9 тапсырма Массив элементтерінің қосындысы Массивтегі барлық элементтердің қосындысын табу.

//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Массив элементтерін енгіз: ");
//        String[] parts = sc.nextLine().split(" ");
//        int sum = 0;
//
//        for (String p : parts) {
//            sum += Integer.parseInt(p);
//        }
//        System.out.println("Қосынды: " + sum);
//    }
//}

// 10 тапсырма Массивтен элемент іздеу Пайдаланушы массив және бір сан X енгізеді.
// Бағдарлама X саны массивтің ішінде бар-жоғын анықтау керек. java да жазып бер ен онай жолмен
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Массив элементтерін енгіз: ");
        String[] parts = sc.nextLine().split(" ");
        int[] arr = new int[parts.length];
        for (int i = 0; i < parts.length; i++) arr[i] = Integer.parseInt(parts[i]);

        System.out.print("Ізделетін X санын енгіз: ");
        int x = sc.nextInt();

        boolean found = false;
        for (int n : arr) {
            if (n == x) {
                found = true;
                break;
            }
        }

        if (found)
            System.out.println("Сан массивте бар");
        else
            System.out.println("Сан массивте жоқ");
    }
}







