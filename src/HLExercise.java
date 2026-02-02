import java.io.FileWriter;

public class HLExercise {

    public static void fileWriting (String day, int avgTemp, boolean hasFinished){
        String data = "" + day + " - " + avgTemp;
        try (FileWriter out = new FileWriter("DaysData.txt", true)){
            out.write("\n"+data);
            //out.close();
            if(hasFinished) out.write("\n");
        } catch (Exception e) {
            e.printStackTrace();
        }
        //out.write();
    }

    public static void average (String[] days, int[][] temps){
        int avg, sum = 0;
        for (int i = 0; i < days.length; i++) {
            for (int j = 0; j < temps[0].length; j++) {
                sum += temps[i][j];
                //System.out.println(sum);
            }
            avg = sum / temps[0].length;
            System.out.println(days[i] + " " + avg);
            if(i == days.length-1) {
                fileWriting(days[i], avg, true);
                return;
            }
            fileWriting(days[i], avg, false);
            sum = 0;
            avg = 0;

        }
        fileWriting("", 0, false);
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
