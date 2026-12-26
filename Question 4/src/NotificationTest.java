//Name: Asiedu Herbert Kweku   ID: 22466148   Q4


public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
        service.add(new EmailNotification("ama@st.ug.edu.gh",
                "Your exam timetable has been published on the portal."));
        service.add(new PushNotification("tok_a1b2c3d4e5", "Assignment 1 is due Friday."));
        service.add(new SmsNotification("12345", "This one should fail."));
        service.add(new SmsNotification("0209876543", "Reminder: register now. ".repeat(8)));

        double total = service.sendAll();
        System.out.printf("%nTotal cost: GHS %.2f%n%n", total);

        service.scheduleAll("2027-01-11 08:00");
    }
}
