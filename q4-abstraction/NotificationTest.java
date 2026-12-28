// Name: Bright Bortey Sackey
// Student ID: 22468444
// Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lectures start Monday."));
        service.add(new SmsNotification("0559876543",
                "Reminder: ".repeat(20) + "register your courses."));
        service.add(new EmailNotification("student@st.ug.edu.gh",
                "Your interim assessment results are now available."));
        service.add(new PushNotification("tok_abc123456", "Library closes at 8pm."));
        service.add(new EmailNotification("wrong-address", "This should fail."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-11 08:00");
    }
}
