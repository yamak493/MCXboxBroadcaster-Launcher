import java.io.*;
import java.net.*;
import java.nio.file.*;

public class MCXboxLauncher {
    private static final String DOWNLOAD_URL = "https://github.com/MCXboxBroadcast/Broadcaster/releases/latest/download/MCXboxBroadcastStandalone.jar";
    private static final String JAR_NAME = "xbox.jar";

    public static void main(String[] args) {
        try {
            File jarFile = new File(JAR_NAME);
            boolean forceUpdateJar = true; // 常に最新のjarをダウンロードする設定
            
            // Download or skip the Jar file
            if (!jarFile.exists() || forceUpdateJar) {
                System.out.println("Starting download of MCXboxBroadcast...");
                downloadJar(jarFile);
                System.out.println("Download complete: " + JAR_NAME);
            } else {
                System.out.println(JAR_NAME + " already exists. Starting execution...");
            }
            
            // Execute xbox.jar
            System.out.println("\n========== Starting Xbox Broadcast ==========\n");
            executeJar(jarFile);
            
        } catch (Exception e) {
            System.err.println("An error occurred:");
            e.printStackTrace();
        }
    }

    /**
     * Downloads the Jar file
     */
    private static void downloadJar(File outputFile) throws IOException {
        String downloadUrl = DOWNLOAD_URL;
        int redirectCount = 0;
        int maxRedirects = 10;
        
        while (redirectCount < maxRedirects) {
            URL url = new URL(downloadUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestProperty("User-Agent", "Mozilla/5.0");
            connection.setInstanceFollowRedirects(false);
            connection.setConnectTimeout(10000);
            connection.setReadTimeout(10000);
            
            int responseCode = connection.getResponseCode();
            
            // Handle redirects
            if (responseCode == HttpURLConnection.HTTP_MOVED_PERM || 
                responseCode == HttpURLConnection.HTTP_MOVED_TEMP ||
                responseCode == HttpURLConnection.HTTP_SEE_OTHER ||
                responseCode == 307 || responseCode == 308) {
                
                String location = connection.getHeaderField("Location");
                connection.disconnect();
                
                if (location != null && !location.isEmpty()) {
                    downloadUrl = location;
                    redirectCount++;
                    System.out.println("Redirecting... (" + redirectCount + ")");
                    continue;
                }
            }
            
            // Success
            if (responseCode == HttpURLConnection.HTTP_OK) {
                try (InputStream in = connection.getInputStream();
                     OutputStream out = new FileOutputStream(outputFile)) {
                    
                    byte[] buffer = new byte[8192];
                    int bytesRead;
                    long totalBytes = 0;
                    
                    while ((bytesRead = in.read(buffer)) != -1) {
                        out.write(buffer, 0, bytesRead);
                        totalBytes += bytesRead;
                        printProgress(totalBytes);
                    }
                    System.out.println("\n");
                } finally {
                    connection.disconnect();
                }
                return;
            }
            
            // Error response
            System.err.println("Error: HTTP response code " + responseCode);
            connection.disconnect();
            throw new IOException("Download failed: HTTP code " + responseCode);
        }
        
        throw new IOException("Maximum redirect count reached");
    }

    /**
     * Displays download progress
     */
    private static void printProgress(long bytes) {
        System.out.print("\rDownloading: " + formatBytes(bytes));
    }

    /**
     * Formats byte counts
     */
    private static String formatBytes(long bytes) {
        if (bytes < 1024) return bytes + " B";
        int exp = (int) (Math.log(bytes) / Math.log(1024));
        String pre = "KMGTPE".charAt(exp - 1) + "";
        return String.format("%.2f %sB", bytes / Math.pow(1024, exp), pre);
    }

    /**
     * Executes the Jar file
     */
    private static void executeJar(File jarFile) throws IOException, InterruptedException {
        ProcessBuilder pb = new ProcessBuilder("java", "-jar", jarFile.getAbsolutePath());
        pb.inheritIO(); // Output logs directly to console
        
        Process process = pb.start();
        int exitCode = process.waitFor();
        
        System.out.println("\n========== Xbox Broadcast finished (Exit code: " + exitCode + ") ==========");
    }
}
