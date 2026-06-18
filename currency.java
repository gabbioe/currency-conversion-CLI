import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.regex.Matcher;
import java.util.regex.Pattern; 


public class currency{
    public static void main(String[] args) throws Exception {
        if(args.length != 3){
            System.out.println("proper usage is: <number> <currency type 1> <currency type 2>");
            System.exit(1);
        }
        double amount = 1.00f;
        try{
            amount = Double.parseDouble(args[0]);
        } catch (NumberFormatException e){
            System.out.println("You must use a number for the first argument.");
            System.exit(1);
            
        }
        String from = args[1].toUpperCase();
        String to = args[2].toUpperCase();

        var client = HttpClient.newHttpClient();

        var request = HttpRequest.newBuilder()
            .uri(URI.create("https://open.er-api.com/v6/latest/" + from))
            .build();

        var response = client.send(request, HttpResponse.BodyHandlers.ofString());
        String responseBody = response.body();
        
        Pattern pattern = Pattern.compile("\"" + to + "\":(\\d+\\.?\\d*)");
        Matcher matcher = pattern.matcher(responseBody);

        if(matcher.find()){
            double rate = Double.parseDouble(matcher.group(1));

            double result = amount * rate;

            System.out.printf("%.2f %s = %.2f %s%n", amount, from, result, to);

        }
        else{
            System.out.println("error, currency " + to + " not found");
            System.exit(1);
        }
    }
}