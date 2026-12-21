import java.util.Scanner;

public class AccessRightsChecker{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Permission Code: ");
        int permissionCode = sc.nextInt();

        System.out.print("Code " + permissionCode + " -> View: ");

        if((permissionCode & 1) !=0){
            System.out.print("Yes");
        }
        else{
            System.out.print("No");
        }

        System.out.print(" | Edit : ");

        if((permissionCode & 2) !=0 ){
            System.out.print("Yes");
        }
        else{
            System.out.print("No");
        }

        System.out.print(" | Delete: ");

        if((permissionCode & 4) !=0){
            System.out.print("Yes");
        }
        else{
            System.out.print("No");
        }

        sc.close();
    }
}
