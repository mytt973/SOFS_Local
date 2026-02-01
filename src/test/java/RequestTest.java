import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import fr.shoto.sofs.res.Create;
import fr.shoto.sofs.res.Request;

import java.io.FileInputStream;
import java.security.KeyStore;
import javax.net.ssl.*;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;

public class RequestTest {



    public static void main(String[] args) {



/*
        HashMap<String, Object> dataAttributes = new HashMap<>();
        dataAttributes.put("name", "123");
        dataAttributes.put("password", "Java");
        String uri="auth/loginServer";
*/
//       Request.post(dataAttributes,uri);
       Request.InitToken();
       //Create cr = new Create();
      //  cr.createUser("oemgl2.0","perogresti");
    }







    public static String toee(){
        System.out.println("k");
        //  System.out.println(data.toString());

        HashMap<String, Object> dataAttributes = new HashMap<>();
        dataAttributes.put("Attribute 1", 123);
        dataAttributes.put("Attribute 2", "POST Request in Java");

        //  DAO dao = new DAO("email@gmail", args);
        /*    HashMap<String , DAO> kk =new HashMap<>();
            kk.put("type of dao",dao);*/

        ObjectMapper objectMapper = new ObjectMapper();
        String requestBody = null;
        try {
            requestBody = objectMapper.writeValueAsString(dataAttributes);//
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        System.out.println(requestBody);
        HttpRequest request = HttpRequest.newBuilder()
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .uri(URI.create("https://localhost:8443/auth/test"))
                .setHeader("Content-Type", "application/json")
                //  .setHeader("Authorization",token)
                .build();

        HttpResponse<String> response = null;
        try {
            response = HttpClient.newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException | InterruptedException e) {
            System.err.println(e);
            throw new RuntimeException(e);
        }

        System.out.println(response.statusCode());
        System.out.println(response.body());
        if(response.statusCode()!=200){
            return "une error est sur venue";
        }
        return (response.body());

    }

}
