import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class Telegram_bot {

    // Token y chat_id de tu bot y tu cuenta
    private static final String TOKEN = "8198962342:AAF_6fbCYA0sOMhn16m3wv9adtnZ9hpSzKo";
    private static final String CHAT_ID = "6564000541";

    // Método que envía mensaje a tu chat
    public static void enviarMensaje(String mensaje) {
        try {
            String urlString = "https://api.telegram.org/bot" + TOKEN + "/sendMessage";

            // Datos que se enviarán en el cuerpo de la solicitud
            String parametros = "chat_id=" + CHAT_ID + "&text=" + mensaje;

            // Crear conexión HTTP
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");

            // Enviar datos
            OutputStream os = conn.getOutputStream();
            os.write(parametros.getBytes());
            os.flush();
            os.close();

            // Verificar respuesta
            int responseCode = conn.getResponseCode();
            System.out.println("Código de respuesta Telegram: " + responseCode);

            conn.disconnect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}