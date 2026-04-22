package ec.gpf.adm.miportal_backend.shared.common;

import org.apache.http.HttpHeaders;
import org.apache.http.HttpResponse;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.apache.http.impl.client.HttpClients;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class SharePointOnlineExample {

    public String accederASharePoint(String url, String usuario, String contraseña) {
        try {
            // Configurar las credenciales
            CredentialsProvider credentialsProvider = new BasicCredentialsProvider();
            credentialsProvider.setCredentials(AuthScope.ANY, new UsernamePasswordCredentials(usuario, contraseña));

            // Crear un cliente HTTP
            HttpClient httpClient = HttpClients.custom()
                    .setDefaultCredentialsProvider(credentialsProvider)
                    .build();

            // Crear la solicitud GET para acceder a la API de SharePoint Online
            HttpGet httpGet = new HttpGet(url + "/_api/web");
            httpGet.setHeader(HttpHeaders.ACCEPT, "application/json;odata=verbose");

            // Ejecutar la solicitud y obtener la respuesta
            HttpResponse response = httpClient.execute(httpGet);

            // Procesar la respuesta
            int statusCode = response.getStatusLine().getStatusCode();

            if (statusCode == 200) {
                // Leer y mostrar la respuesta
                BufferedReader reader = new BufferedReader(new InputStreamReader(response.getEntity().getContent()));
                String line;
                while ((line = reader.readLine()) != null) {
                    return line;
                }
            } else {
                return "Error al acceder a SharePoint. Código de estado:" + statusCode;
            }

        } catch (IOException e) {
            e.printStackTrace();
            return "error ";
        }
        return "URL:" + url;
    }
}
