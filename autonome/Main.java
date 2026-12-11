package autonome;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import javax.imageio.ImageIO;

public class Main {
   public static void main(String[] args) throws Exception {
        String apiUrl = "http://localhost:8080/extra2/api/patients";

        HttpResponse<String> res = HttpClient.newHttpClient().send(HttpRequest.newBuilder(URI.create(apiUrl)).GET().build(), HttpResponse.BodyHandlers.ofString());

        List<PatientApi> patients = new Gson().fromJson(res.body(), new TypeToken<List<PatientApi>>() {}.getType());

        for (PatientApi p : patients) {
            String contenuQr = "http://10.126.60.110/extra2/fichePatient.php?id=" + p.idPatient;

            var matrix = new MultiFormatWriter().encode(contenuQr, BarcodeFormat.QR_CODE, 300, 300);
            BufferedImage qr = MatrixToImageWriter.toBufferedImage(matrix);
            BufferedImage jpg = new BufferedImage(300, 300, BufferedImage.TYPE_INT_RGB);
            jpg.createGraphics().drawImage(qr, 0, 0, Color.WHITE, null);

            File dossier = new File("/usr/local/cd/patient/" + p.idPatient + "/qrcode");
            dossier.mkdirs();

            File fichierJpeg = new File(dossier, p.idPatient + "-qrcode.jpeg");
            ImageIO.write(jpg, "jpeg", fichierJpeg);
        }
    }
}
