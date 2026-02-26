import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;

public class Main {
    public static void main(String[] args) {
        ObjectMapper om = new ObjectMapper();
        try {
            Pollo p = om.readValue(new File ("pollito.json"), Pollo.class);
            System.out.println(p);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}