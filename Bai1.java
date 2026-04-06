import java.util.Arrays;
import java.util.Scanner;

public class Bai1 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so luong phan tu cua mang: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu thu " + i + ": ");
            arr[i] = sc.nextInt();
        }

        System.out.println("\n--- KET QUA ---");
        System.out.print("Mang vua nhap: ");
        xuatMang(arr);

        System.out.print("\nNhap so nguyen x can tim vi tri: ");
        int x = sc.nextInt();
        int viTriX = timViTri(arr, x);
        if (viTriX != -1) {
            System.out.println("Vi tri cua " + x + " trong mang la: " + viTriX);
        } else {
            System.out.println("Khong tim thay " + x + " trong mang.");
        }

        System.out.println("Gia tri lon nhat: " + timMax(arr));
        System.out.println("Gia tri nho nhat: " + timMin(arr));
        System.out.println("Vi tri phan tu lon nhat: " + timViTriMax(arr));

        sapXepTang(arr);
        System.out.print("Mang sau khi sap xep tang dan: ");
        xuatMang(arr);
        
        sc.close();
    }

    public static void xuatMang(int[] arr) {
        System.out.println(Arrays.toString(arr));
    }

    public static int timViTri(int[] arr, int x) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) return i;
        }
        return -1;
    }

    public static int timMax(int[] arr) {
        int max = arr[0];
        for (int val : arr) {
            if (val > max) max = val;
        }
        return max;
    }

    public static int timMin(int[] arr) {
        int min = arr[0];
        for (int val : arr) {
            if (val < min) min = val;
        }
        return min;
    }

    public static int timViTriMax(int[] arr) {
        int viTri = 0;
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
                viTri = i;
            }
        }
        return viTri;
    }

    public static void sapXepTang(int[] arr) {
        Arrays.sort(arr);
    }
}