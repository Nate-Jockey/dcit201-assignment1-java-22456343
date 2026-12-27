public class NotificationTest {
    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        service.add(new SmsNotification(
                "0241234567",
                "Your examination timetable is now available."
        ));

        service.add(new EmailNotification(
                "student@gmail.com",
                "Please check your university email for important updates."
        ));

        service.add(new PushNotification(
                "tok_1234567890",
                "You have received a new notification from your faculty."
        ));

        service.add(new SmsNotification(
                "12345",
                "This notification has an invalid phone number."
        ));

        service.add(new SmsNotification(
                "0551234567",
                "Dear student, this is an important announcement from "
                + "the faculty. Please ensure that you attend all your "
                + "scheduled lectures and submit your assignments before "
                + "the stated deadlines. Thank you for your cooperation."
        ));

       double totalCost = service.sendAll();

       System.out.printf("%nTotal Notification Cost: GHS %.2f%n",
                totalCost);
                
       service.scheduleAll("2027-01-05 09:00 AM");
    }         
}
