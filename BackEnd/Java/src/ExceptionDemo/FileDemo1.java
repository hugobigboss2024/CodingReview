package ExceptionDemo;

import java.io.File;
import java.io.FileFilter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Arrays;

public class FileDemo1 {
    public static void main(String[] args) throws IOException {
        // file
        // 構造方法
        // File(String pathname) 根據文件路徑創建文件對象
        String str = "C:\\it\\javajava\\javas\\src\\ExceptionDemo\\FileDemo1.java";
        File f1 = new File(str);
        System.out.println(f1);

        // File(String parent, String child) 根據父路徑名字符串和子路徑名字符串建建對象
        String parent = "C:\\it\\javajava\\javas\\src\\ExceptionDemo";
        String child = "FileDemo1.java";
        File f2 = new File(parent, child);
        System.out.println(f2);

        // File(File parent, String child) 根據父路徑名對應文件對象和子路徑名字符串建建對象
        File parent1 = new File("C:\\it\\javajava\\javas\\src\\ExceptionDemo");
        File f3 = new File(parent1, child);
        System.out.println(f3);

        // 成員方法(判斷/獲取)
        // boolean isDirectory() 判斷此路徑名表示的File是否為文件夾
        System.out.println(parent1.isDirectory());
        // boolean isFile() 判斷此路徑名表示的File是否為文件
        System.out.println(f3.isFile());
        // boolean exists() 判斷此路徑名表示的File是否存在
        System.out.println(f3.exists());
        // long length() 返回文件的大小(字節數量)
        System.out.println(f3.length());
        // String getAbsolutePath() 返回文件的絕對路徑
        System.out.println(f3.getAbsolutePath());
        // String getPath() 返回定義文件時使用的路徑
        System.out.println(f3.getPath());
        // String getName() 返回文件的名稱(帶後綴)
        System.out.println(f3.getName());
        // long lastModified() 返回文件的最後修改時間
        System.out.println(f3.lastModified());

        // 成員方法(創建/刪除)
        // boolean createNewFile() 創建一個新的空的文件
        File f4 = new File("C:\\it\\t.md");
        boolean b = f4.createNewFile();
        System.out.println(b);
        // boolean mkdir() 創建單級文件夾
        File f5 = new File("C:\\it\\file");
        boolean b1 = f5.mkdir();
        System.out.println(b1);
        // boolean mkdirs() 創建多級文件夾
        File f6 = new File("C:\\it\\file\\1\\2");
        File f7 = new File("C:\\it\\file\\1");
        boolean b2 = f6.mkdirs();
        System.out.println(b2);
        // boolean delete() 刪除文件,空文件夾
        System.out.println(f4.delete());
        System.out.println(f6.delete());
        System.out.println(f7.delete());
        System.out.println(f5.delete());

        // 獲取并遍歷
        File f8 = new File("C:\\it");
        
        // static File[] listRoots() 列出可用的文件系統根
        File[] arr = File.listRoots();
        System.out.println(Arrays.toString(arr));
        // String[] list() 獲取當前路徑下所有內容
        String[] list1 = f8.list();
        System.out.println(Arrays.toString(list1));
        // String[] list(FilenameFilter filter) 利用文件名過濾器獲取當前該路徑下的所有內容
        String[] list2 = f8.list(new FilenameFilter() {
            @Override
            public boolean accept(File dir, String name){
                File src = new File(dir, name);
                return src.isFile() && name.endsWith(".md");
            }
        });
        System.out.println(".md " + Arrays.toString(list2));
        // file[] listFiles() 獲取當前路徑下所有內容
        File[] files = f8.listFiles();
        for(File file : files){
            System.out.println("file: " + file);
        }
        // file[] listFiles(FileFilter filter)  利用文件名過濾器獲取當前該路徑下的所有內容
        File[] arr2 = f8.listFiles(new FileFilter() {
            @Override
            public boolean accept(File pathName){
                return pathName.isFile() && pathName.getName().endsWith(".md");
            }
        });
        for(File file : arr2){
            System.out.println(".md: " + file);
        }
        // file[] listFiles(FilenameFilter filter) 利用文件名過濾器獲取當前該路徑下的所有內容
        File[] arr3 = f8.listFiles(new FilenameFilter() {
            @Override
            public boolean accept(File dir, String name){
                File src = new File(dir, name);
                return src.isFile() && name.endsWith(".md");
            }
        });
        for(File file : arr3){
            System.out.println("md: " + file);
        }
    }
}
