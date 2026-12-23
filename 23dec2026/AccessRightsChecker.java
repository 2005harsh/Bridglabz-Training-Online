import java.util.*;
public class AccessRightsChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int code = sc.nextInt();
        boolean view = (code & 1) != 0;
        boolean edit = (code & 2) != 0;
        boolean delete = (code & 4) != 0;
        System.out.println("code : " + code + " -> View : " + (view ? "yes" : "No")+ " | Edit : " + (edit ? "yes" : "No") + " | Delete : " + (delete ? "Yes" : "NO"));
        sc.close();

    }
}
