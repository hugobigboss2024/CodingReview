package API.RuntimeDemo;

import java.io.IOException;

public class RuntimeDemo1 {
    public static void main(String[] args) throws IOException {
        // public static Runtime getRuntime()
        Runtime r =  Runtime.getRuntime();
        Runtime r1 =  Runtime.getRuntime();
        System.out.println(r == r1);
        // public int avilabeProcessors()
        System.out.println("avilabeProcessors: " + Runtime.getRuntime().availableProcessors());
        // public long maxMemory()
        System.out.println("maxMemory: " + Runtime.getRuntime().maxMemory() + " byte");
        System.out.println("maxMemory: " + Runtime.getRuntime().maxMemory() / 1024 + " kb");
        System.out.println("maxMemory: " + Runtime.getRuntime().maxMemory() / 1024 /1024 + " mb");
        System.out.println("maxMemory: " + (double)Runtime.getRuntime().maxMemory() / 1024 /1024 / 1024 + " gb");
        // public long totalMemory()
        System.out.println("totalMemory: " + Runtime.getRuntime().totalMemory() + " byte");
        // public long freeMemory()
        System.out.println("freeMemory: " + Runtime.getRuntime().freeMemory() + " byte");
        // public Process exec(String command)
        // exec 需要用上throws IOException或try catch
        Runtime.getRuntime().exec("ipconfig");
        /* 你必須讀 Process 的 InputStream / ErrorStream，才會看到結果。
        Process p = Runtime.getRuntime().exec("ipconfig");
        try (var in = new java.io.BufferedReader(
            new java.io.InputStreamReader(p.getInputStream()))) {
            String line;
            while ((line = in.readLine()) != null) {
                System.out.println(line);
    }
}
        */
        // public void exit(int status)
        Runtime.getRuntime().exit(0);
        System.out.println("isit exit runtime?");
        
    }
}
