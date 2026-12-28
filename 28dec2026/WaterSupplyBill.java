import java.util.*;
public class WaterSupplyBill {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double usage = sc.nextDouble();
        double charge = 0;
        double rebate = 0;
        double levy = 0;
        if(usage <= 20){
            charge = usage * 15;
        }else if(usage <= 50){
            charge = (20*15) + (usage - 20) * 28;

        }else{
            charge = (20 * 15) + (30 * 28) + (usage - 50) * 42;
        }

        if(usage < 15){
            rebate = 100;
        }else if(usage > 60){
            levy = charge * 0.12;
        }
        double total = charge + levy - rebate;
        System.out.println("Usgae charge is :" + charge);
        if(levy > 0){
            System.out.println("LEVY IS :" + levy);
        }else{
            System.out.println("rebate IS :" + rebate);
        }
        System.out.println("TOTAL IS :" + total);





    }
}
