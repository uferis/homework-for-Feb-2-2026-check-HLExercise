import java.io.FileWriter;

public class WriteDataIntoFile {

    public static void main(String[] args) {
        String[] userList = {"Eva, Emka, Jonce, Tomka"};
        String data = "";
        for(int i = 0; i < userList.length; i++){
            if ( i == 0 ){
                data += userList[i];
            } else {
                data += ", " + userList[i];
            }
        }

        try{
            FileWriter output = new FileWriter("Users.tx");
            output.write(data);
            output.close();
        } catch (Exception e){
            e.printStackTrace();
        }

    }
}
