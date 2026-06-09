public class StringSensitiveWordReplacement {
    public static void main(String[] args) {
        
        String talk = "Hello, TMD";


        String[] arr = {"TMD","CNM","SB","MLGB"};

        for(int i = 0; i < arr.length; i++){
            talk = talk.replace("TMD", "***");
        }

        System.out.println(talk);



    }
}
