import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;

public class URLFetcherThread implements Runnable {

    private String urlString;

    public URLFetcherThread(String url) {
        this.urlString = url;
    }

    @Override
    public void run() {

        try {
            URL url = new URL(urlString);

            try (BufferedReader reader =
                         new BufferedReader(
                                 new InputStreamReader(url.openStream()))) {

                String line;

                while ((line = reader.readLine()) != null) {

                    String[] parts = line.split("(?=<)");

                    for (String part : parts) {

                        part = part.trim();

                        if (part.startsWith("<!doctype")
                                || part.startsWith("<html")
                                || part.startsWith("<head>")
                                || part.startsWith("<title>")) {

                            System.out.println("Thread ["
                                    + Thread.currentThread().getName()
                                    + "]: Line from URL: " + part);
                        }
                    }
                }
            }

        } catch (MalformedURLException e) {
            System.err.println("Thread ["
                    + Thread.currentThread().getName()
                    + "]: Invalid URL - " + e.getMessage());

        } catch (IOException e) {
            System.err.println("Thread ["
                    + Thread.currentThread().getName()
                    + "]: I/O Error - " + e.getMessage());
        }
    }
}