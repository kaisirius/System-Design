public class App {
    public static void main(String[] args) throws Exception {
        WebCrawler webCrawler = new WebCrawler();
        System.out.println(webCrawler.crawl("https://example.com/0"));
    }
}
