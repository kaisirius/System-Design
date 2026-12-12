import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HttpParser {
  private Map<String, List<String>> webPage;
  public HttpParser() {
    webPage = new HashMap<>();

    webPage.put("https://example.com/0", new ArrayList<>(List.of("https://example.com/1", "https://example.com/3", "https://notexample.com/0")));
    webPage.put("https://example.com/3", new ArrayList<>(List.of("https://notexample.com/0", "https://example.com/2", "https://example.com/0")));
  }

  public List<String> getParsedURLs(String url) {
    if(webPage.containsKey(url)) return webPage.get(url); 
    else return new ArrayList<>();
  }
}
