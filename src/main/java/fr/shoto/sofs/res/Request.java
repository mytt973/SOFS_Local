package fr.shoto.sofs.res;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Random;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.security.KeyStore;
import java.io.FileInputStream;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;


public class Request {



        private static String token;

//        System.setProperty("javax.net.ssl.trustStore", "chemin/vers/votre/keystore");
//System.setProperty("javax.net.ssl.trustStorePassword", "votremotdepasse");


    /**
     * 1er request pour se connecter au serveur backend et récupérer un token
     * @return Le jwt token
     */
        private static String login(){
            HashMap<String, Object> dataAttributes = new HashMap<>();
            dataAttributes.put("name", "123");
            dataAttributes.put("password", "Java");
           // dataAttributes.put("id", "f22,Raptor4hmm");//1ece0d16-d85d-4682-8885-6a9add936843
            String jwt= null;// System.out.println(jwt);
            try {
                jwt = post(dataAttributes,"auth/loginServer");
            } catch (Exception e) {
                System.out.println(e);
                throw new RuntimeException(e);
            }
            return jwt;
        }

    /**
     * Rendre le token disponible dans toute l'application
      */
    public static void InitToken(){
            token="m";
            token="Bearer "+login();
        };


       /* public  static String get(String uri){//todo get struct/perso
            HttpRequest request = HttpRequest.newBuilder()
                    .GET()
                    .uri(URI.create("https://127.0.0.1:8443/"+uri))
                    .setHeader("Content-Type", "application/json")
                    .build();

            HttpResponse<String> response = null;
            try {
                response = HttpClient.newHttpClient()
                        .send(request, HttpResponse.BodyHandlers.ofString());
            } catch (IOException | InterruptedException e) {
                throw new RuntimeException(e);
            }

            System.out.println(response.statusCode());
            System.out.println(response.body());
            return (response.body());

        }*/


    /**
     * @description Sert à faire des request POST au backend avec un token
     * @param dataAttributes Corps de la request
     * @param uri Route de la request
     * @return La réponse de la request
     * @throws Exception
     */
        public static String post(HashMap<String, Object> dataAttributes,String uri) throws Exception {
            System.out.println("k");

            //  System.out.println(dataAttributes.toString());
            if(dataAttributes.isEmpty()) {
                HashMap<String, Object> data = new HashMap<>();
                dataAttributes.put("Attribute 1", 123);
                dataAttributes.put("Attribute 2", "POST Request in Java");
                dataAttributes=data;
            }
            // String oklm=Request.post(map,"");




            // dataAttributes.put("id", "f22");
/** @Utils si besoin de faire des request en https avec un keystore.p12
 * replacé les valeurs d'exemple
            KeyStore keyStore = KeyStore.getInstance("exempleInstance");
            try (var keyStoreStream = new FileInputStream("./config/keystore.p12")) {
                keyStore.load(keyStoreStream, "exempleMDP".toCharArray());
            }

            // Créer un KeyManagerFactory
            KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
            keyManagerFactory.init(keyStore, "exempleMDP".toCharArray());

            // Créer un TrustManagerFactory
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init(keyStore);

            // Créer un SSLContext
            SSLContext sslContext = SSLContext.getInstance("TLS");
            sslContext.init(keyManagerFactory.getKeyManagers(), trustManagerFactory.getTrustManagers(), null);
*/
            // Créer un HttpClient avec SSLContext
            HttpClient client = HttpClient.newBuilder()
                   // .sslContext(sslContext)
                    .build();

            //créer la requestBody
          //  HttpClient client = HttpClient.newBuilder().build();

            ObjectMapper objectMapper = new ObjectMapper();
            String requestBody = null;
            try {
                requestBody = objectMapper.writeValueAsString(dataAttributes);//
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

            HttpResponse<String> response=null;
            // Créer une requête HTTP
         if(token=="m")   {
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(new URI("http://localhost:8043/" + uri))
                        .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                        .setHeader("Content-Type", "application/json")
                        //.setHeader("Authorization", token)
                        .build();
                response=client.send(request, HttpResponse.BodyHandlers.ofString());
         }else
            {
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(new URI("http://localhost:8043/" + uri))
                        .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                        .setHeader("Content-Type", "application/json")
                        .setHeader("Authorization", token)
                        .build();

                response= client.send(request, HttpResponse.BodyHandlers.ofString());

            }

            // Envoyer la requête et obtenir la réponse

            // Afficher la réponse
            System.out.println(response.statusCode());
           // System.out.println(response.body());
            return response.body();
        }

    /**
     * @param length taille de la chaine
     * @return une chaine de character aléatoire
     */
        public static String generatePassword(int length) {
            String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
            Random random = new Random();
            StringBuilder password = new StringBuilder();

            for (int i = 0; i < length; i++) {
                password.append(chars.charAt(random.nextInt(chars.length())));
            }

            return password.toString();
        }

}
