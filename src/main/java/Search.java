import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class Search {
    public static String buildUrl(String userData) {
        String url = "https://ru.wikipedia.org/w/api.php?action=query&list=search&utf8=&format=json&srsearch=";
        return url + URLEncoder.encode(userData, StandardCharsets.UTF_8);
    }
}
