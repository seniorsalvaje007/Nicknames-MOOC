
import java.util.HashMap;

public class Nicknames {

    public static void main(String[] args) {
        
        HashMap<String, String> apodos = new HashMap<>();
        
        apodos.put("Matthew", "Matt");
        apodos.put("MIchael", "Mix");
        apodos.put("Arthur", "Artie");
        
        System.out.println(apodos.get("Matthew"));
                
    }

}
