package com.example.finalss;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import javax.net.ssl.HttpsURLConnection;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Objects;


public class GoogleTranslate {


    private String key;

    public GoogleTranslate(String apiKey) {
        key = apiKey;
    }


    String translte(String text, String from, String to) {
        StringBuilder result = new StringBuilder();
        try {
            String encodedText = URLEncoder.encode(text, "UTF-8");
            String urlStr = "https://translation.googleapis.com/language/translate/v2?key=AIzaSyDCMoV8kuF5oe4aSNcuKCFh0DMAK1nqxYA" + key + "&q= Hello. How are you?" + encodedText + "&target= ja" + to + "&source= en" + from +"&format=text";

            URL url = new URL(urlStr);

            HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
            InputStream stream;
            if (conn.getResponseCode() == 200) //success
            {
                stream = conn.getInputStream();
                System.out.println("Successful");
            } else
                stream = conn.getErrorStream();
            System.out.println("Failed");

            BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
            String line;
            while ((line = reader.readLine()) != null) {
                result.append(line);
            }


            JsonParser parser = new JsonParser();



            JsonElement element = parser.parse(result.toString());

            if (element.isJsonObject()) {
                JsonObject obj = element.getAsJsonObject();
                if (obj.get("error") == null) {
                    String translatedText = obj.get("data").getAsJsonObject().
                            get("translations").getAsJsonArray().
                            get(0).getAsJsonObject().
                            get("translatedText").getAsString();
                    return translatedText;
                }
            }

            if (conn.getResponseCode() != 200) {
                System.err.println(result);
            }

        } catch (IOException | JsonSyntaxException ex) {
            System.err.println(ex.getMessage());
        }

        return null;







    }

    public static void main(String[] args) throws IOException {

        GoogleTranslate translator = new GoogleTranslate("AIzaSyDCMoV8kuF5oe4aSNcuKCFh0DMAK1nqxYA");
        String text = translator.translte("Hello. How are you?", "en", "ja");
        System.out.println(text);
        Parent root = FXMLLoader.load(Objects.requireNonNull(TestFinalAPI.class.getResource("hello-view.fxml")));
        new Scene(root);
    }


}
