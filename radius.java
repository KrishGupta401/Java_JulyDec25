import java.util.*;

class radius {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Radius : ");
        int r = sc.nextInt();

        int area1 = (int) (Math.PI * r * r);
        float area2 = (float) (Math.PI * r * r);
        System.out.println(area1);
        System.out.println(area2);
        
        sc.close();
    }
}