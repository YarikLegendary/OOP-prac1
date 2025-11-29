import java.io.IOException;
import java.net.HttpURLConnection;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.List;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

public class Parsing {

    public static Query buildConnection(String searchURL) {
        try {
            URL url = new URL(searchURL);
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setRequestProperty("User-Agent",
                    "MyWikiApp/1.0 (Student Project; java)");
            int responseCode = httpURLConnection.getResponseCode();

            if (responseCode == HttpURLConnection.HTTP_OK) {
                InputStreamReader reader = new InputStreamReader(httpURLConnection.getInputStream());
                Gson gson = new Gson();

                JsonObject root = gson.fromJson(reader, JsonObject.class);
                JsonObject queryJson = root.getAsJsonObject("query");
                Query response = gson.fromJson(queryJson, Query.class);

                reader.close();
                return response;

            } else {
                System.out.println("HTTP error: " + responseCode);
            }

        } catch (IOException e) {
            System.out.println("Internet connection error" + e.toString());
        }
        return null;
    }
    public static List<SearchResult> parseWiki(String searchURL) {

        Query response = buildConnection(searchURL);

        if (response != null && response.getSearch() != null) {

            System.out.println("Всего найдено: " + response.getSearchinfo().getTotalhits());

            List<SearchResult> results = response.getSearch();

            for (int i = 0; i < results.size(); i++) {
                SearchResult result = results.get(i);
                System.out.println((i + 1) + ". " + result.getTitle());
            }
            return results;
        }
         else {
            System.out.println("Не удалось получить данные");
        }
        return null;
    }
        public static void link(List<SearchResult> results, int artNum){

            if (artNum >= 1 && artNum <= results.size()) {
                SearchResult selected = results.get(artNum - 1);
                String artUrl = "https://ru.wikipedia.org/w/index.php?curid=" + selected.getPageid();

                System.out.println("Вы выбрали: " + selected.getTitle());
                System.out.println("Ссылка на статью: " + artUrl);
        }
            else System.out.println("Выбран неверный номер");
    }
}
