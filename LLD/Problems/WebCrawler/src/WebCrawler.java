import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class WebCrawler {
  private String hostName;
  private ExecutorService executorService;
  private AtomicInteger urlsToCrawl;
  private Map<String, Boolean> visitedURLs;

  public WebCrawler() {
    hostName = null;
    executorService = Executors.newFixedThreadPool(3);
    urlsToCrawl = new AtomicInteger(0);
    visitedURLs = new ConcurrentHashMap<>();
  }

  public class CrawlTask implements Runnable {
    public String url;
    public CrawlTask(String url) {
      this.url = url;
    }

    @Override 
    public void run() {
      HttpParser parser = new HttpParser();
      List<String> urlsOnThisPage = parser.getParsedURLs(url);

      for(String urlOnPage: urlsOnThisPage) {
        String domain = urlOnPage.split("/")[2];

        if(domain.equals(hostName) && visitedURLs.putIfAbsent(urlOnPage, true) == null) {
          urlsToCrawl.addAndGet(1);

          executorService.submit(new CrawlTask(urlOnPage));
        }
      }

      urlsToCrawl.addAndGet(-1);
    }
  }

  public List<String> crawl(String startURL) {
    String[] splitURL = startURL.split("/");
    this.hostName = splitURL[2];

    urlsToCrawl.addAndGet(1);
    visitedURLs.put(startURL, true);

    executorService.submit(new CrawlTask(startURL));

    while(urlsToCrawl.get() > 0) {
      try {
        Thread.sleep(100);
      } catch(Exception e) {
        System.out.println(e);
      }
    }
    executorService.shutdown();
    return new ArrayList<>(visitedURLs.keySet());
  }
}

