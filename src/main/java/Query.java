import java.util.List;

public class Query {

    private SearchInfo searchinfo;
    private List<SearchResult> search;

    public static class SearchInfo {
        private int totalhits;

        public int getTotalhits() { return totalhits; }
        public void setTotalhits(int totalhits) { this.totalhits = totalhits; }
    }

    public SearchInfo getSearchinfo() { return searchinfo; }
    public void setSearchinfo(SearchInfo searchinfo) { this.searchinfo = searchinfo; }

    public List<SearchResult> getSearch() { return search; }
    public void setSearch(List<SearchResult> search) { this.search = search; }

}