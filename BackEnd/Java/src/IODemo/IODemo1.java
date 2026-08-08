package IODemo;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class IODemo1 {
    public static void main(String[] args) throws IOException {
        // 

        // FileOutputStream
        // 創建對象
        FileOutputStream fos = new FileOutputStream("javas\\src\\Extends\\a.txt");
        // 寫出數據
        fos.write(99);
        // 釋放資源
        fos.close();

        // FileReader
        FileInputStream fis = new FileInputStream("javas\\src\\Extends\\b.txt");
        FileReader fr = new FileReader("javas\\src\\Extends\\b.txt");

        int b1 = fr.read();
        System.out.println("b1: " + b1);
        int b2 = fr.read();
        System.out.println("b2: " + b2);
        int b3 = fr.read();
        System.out.println("b3: " + b3);
        System.out.println("char b3: " + ((char) b3));
        int b4 = fr.read();
        System.out.println("b4: " + b4);
        fr.close();

        // FileWriter
        FileWriter fw = new FileWriter("javas\\src\\Extends\\a.txt");

        fw.write("helloword");
        fw.write("123456789");
        fw.flush();
        fw.write("輸入輸出");
        fw.write(100);
        fw.close();
    }
}
