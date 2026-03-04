//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        String url = "https://www.example.com";

        URLFetcherThread fetcher = new URLFetcherThread(url);
        Thread thread = new Thread(fetcher);

        thread.setName("FetcherThread-1");

        System.out.println("Main thread continues processing...");
        thread.start();
    }
}