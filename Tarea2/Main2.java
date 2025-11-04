import java.util.ArrayList;
import java.util.List;

public class Main2 {
    public static void main(String[] args) {
        // Create a list to hold different types of notifications
        List<Notification> notifications = new ArrayList<>();
        notifications.add(new EmailNotification("user@example.com", "Tu factura está lista."));
        notifications.add(new SmsNotification("+1234567890", "Tu paquete ha sido enviado."));
        notifications.add(new PushNotification("device-token-123", "Tienes un nuevo mensaje."));

        // Create the notification service
        NotificationService notificationService = new NotificationService();

        // Send the batch of notifications
        System.out.println("--- Enviando lote de notificaciones ---");
        notificationService.sendBatch(notifications);
        System.out.println("--- Lote de notificaciones enviado ---");
    }
}
