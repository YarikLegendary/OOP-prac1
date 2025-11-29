import java.util.List;

public class Main {

    public static void main(String[] args) {

        String userData = Scan.getdata();
        System.out.println("Поиск результатов по запросу: " + userData);

        String searchURL = Search.buildUrl(userData);

        List<SearchResult> results = Parsing.parseWiki(searchURL);
        if (results == null || results.isEmpty()) {
            System.out.println("Нет статей для выбора");
            return; // завершаем программу
        }
        int artNum = ScanInt.getdata();
        Parsing.link(results, artNum);
    }
}