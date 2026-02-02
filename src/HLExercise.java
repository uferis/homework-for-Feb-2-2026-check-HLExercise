import java.io.FileWriter;

public class HLExercise {

    public static void fileWriting (String data){
        //String data = "" + day + " - " + avgTemp;
        try {
            FileWriter out = new FileWriter("DaysData.txt");
            out.write(data);
            out.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        //out.write();
    }

    public static void average (String[] days, int[][] temps){
        int avg, sum = 0;
        String data = "";
        for (int i = 0; i < days.length; i++) {
            for (int j = 0; j < temps[0].length; j++) {
                sum += temps[i][j];
                //System.out.println(sum);
            }
            avg = sum / temps[0].length;
            System.out.println(days[i] + " " + avg);
            if ( i == 0 ){
                data += days[i] + " - " + avg;
            } else {
                data += ", " + days[i] + " - " + avg;
            }
            sum = 0;
            avg = 0;

        }
        fileWriting(data);
    }

    public static void main(String[] args) {
        String[] days = new String[] {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
        int[][] temps = new int[][] {
                {12,13,14,15,16,17,18,19,20,21,22,23,24,23,22,21,20,19,18,17,16,15,14,13},
                {11,12,13,14,15,16,17,18,19,20,21,22,23,22,21,20,19,18,17,16,15,14,13,12},
                {10,11,12,13,14,15,16,17,18,19,20,21,22,21,20,19,18,17,16,15,14,13,12,11},
                {9,10,11,12,13,14,15,16,17,18,19,20,21,20,19,18,17,16,15,14,13,12,11,10},
                {8,9,10,11,12,13,14,15,16,17,18,19,20,19,18,17,16,15,14,13,12,11,10,9},
                {7,8,9,10,11,12,13,14,15,16,17,18,19,18,17,16,15,14,13,12,11,10,9,8},
                {6,7,8,9,10,11,12,13,14,15,16,17,18,17,16,15,14,13,12,11,10,9,8,7}
        };
        average(days, temps);
    }
}
