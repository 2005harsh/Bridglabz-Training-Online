
public class ExactChange {
    public static void main(String[] args) {
        int paid = 2000;
        int fare = 637;

        int change = paid - fare;

        int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};

        System.out.println("Change Owed: Rs " + change);

        for (int note : notes) {
            int count = change / note;

            if (count > 0) {
                System.out.print(note + "x" + count + " | ");
            }

            change = change % note;
        }
    }
}
