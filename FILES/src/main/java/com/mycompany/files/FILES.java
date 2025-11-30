

package com.mycompany.files;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;



public class FILES {

    public static void main(String[] args) throws FileNotFoundException, IOException {
        File Efile = new File("Even.data");
        FileOutputStream Efos = new FileOutputStream(Efile);
       // DataOutputStream Edos = new DataOutputStream(Efos); 
        File Ofile = new File("odd.data");
        FileOutputStream Ofos = new FileOutputStream(Ofile);
       // DataOutputStream Odos = new DataOutputStream(Ofos); 
        Scanner scn = new Scanner (System.in);
        int x ;
        System.out.println("enter the length of array");
        x = scn.nextInt();
        int  [] Arr = new int [x];
        System.out.println("insert the arry values");
        for (int i = 0; i < x ; i++) {
            Arr [i] = scn.nextInt(); 
        }
       writeArraytoFile( Arr ,"numbe.data");
        
        for (int i =0 ; i < x ; i++){
            int X = Arr[i]%2;
            if (X == 0){ 
                Efos.write(Arr[i]);
                Efos.close();
            }
            else{
                Ofos.write(Arr[i]);
                Ofos.close();
            }
    }
    }
   private static void writeArraytoFile ( int[] array , String fileName) throws IOException {
       File file = new File (fileName);
       FileOutputStream fos = new FileOutputStream(file);
       //DataOutputStream dos = new FileOutputStream(fos);
        int x = array.length + 1 ;
       for (int i = 0 ; i < x ; i++){
           int R = array[i];
           fos.write(R);
       }
       fos.close();

}
   private static void  readArrayFromFile ( int array [] , String fileName) throws IOException {
       File file = new File (fileName);  
       FileInputStream fis = new FileInputStream (file);
       DataInputStream dis = new DataInputStream(fis);
       int x = array.length + 1 ;
        for (int i = 0; i < x ; i++) {
          array[i] = dis.readInt();
        }
        dis.close();
   }
}


