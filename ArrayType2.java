import java.lang.*;
import java.util.ArrayList;

public class ArrayType2 {
    public static void main(String[] args){

    String[] [] a={{"Pranjal","Akash","Yashraj","Raj","Sangraj"},{"Pranav","Shlok","Abhiraj","Darshan","Samarth"}};

    for(int i=0;i<a.length;i++){
        for(int j=0;j<a[i].length;j++){
            System.out.println(a[i][j]);
            
        }
        System.out.println();
    }
}
}
