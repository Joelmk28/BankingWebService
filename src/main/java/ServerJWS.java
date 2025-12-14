import com.jmk.ws.BankAccountService;

import jakarta.xml.ws.Endpoint;

public class ServerJWS {
    public static void main(String[] args) {
       String url = "http://0.0.0.0:8686/";
       Endpoint.publish(url, new BankAccountService());
       System.out.println("Web service de banking deployé sur http://0.0.0.0:8686/");
    }
}