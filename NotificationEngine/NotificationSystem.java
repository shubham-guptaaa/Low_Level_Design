
import java.util.List;
import java.util.ArrayList;

// <<abstract>>
interface INotification{
    String getContent();
}

// Concrete Notification: simple text notification.

class SimpleNotification implements INotification{
    private String text;

    public SimpleNotification(String text) {
        this.text = text;
    }

    public String getContent(){
        return text;
    }
}

// Abstract Decorator: wraps a Notification object.
// <<abstract>>
abstract class INotificationDecorator implements INotification{
    protected INotification notification;

    public INotificationDecorator(INotification n){
        this.notification = n;
    }
}

// Decorator to add a timestamp to the content.

class TimeStampDecorator extends INotificationDecorator{
    public TimeStampDecorator(INotification n){
        super(n);
    }

    public String getContent(){
        return "[2026-05-22 14:52:00] " + notification.getContent();
    }

}
// Decorator to append a signature to the content.

class SignatureDecorator extends INotificationDecorator{
    private String signature;

    public SignatureDecorator(INotification n, String signature){
        super(n);
        this.signature = signature;
    }

    public String getContent(){
        return notification.getContent() + "\n-- " + signature + "\n\n";
    }
}

/*============================
  Observer Pattern Components
=============================*/

// Observer interface: each observer gets an update with a Notification pointer.

// <<abstract>>
interface IObserver{
    void update();
}

// <<abstract>>
interface IObservable{
    void addObserver(IObserver observer);
    void removeObserver(IObserver observer);
    void notifyObservers();
}

class NotificationObservable implements IObservable{
    private List<IObserver> observers = new ArrayList<>();
    private INotification currentNotification = null;

    public void addObserver(IObserver obs) {
        observers.add(obs);
    }

    public void removeObserver(IObserver obs) {
        observers.remove(obs);
    }

    public void notifyObservers() {
        for (IObserver obs : observers) {
            obs.update();
        }
    }

    public void setNotification(INotification notification) {
        this.currentNotification = notification;
        notifyObservers();
    }

    public INotification getNotification() {
        return currentNotification;
    }

    public String getNotificationContent() {
        return currentNotification.getContent();
    }
}

/*============================
       NotificationService
=============================*/

// The NotificationService manages notifications. It keeps track of notifications. 
// Any client code will interact with this service.

// Singleton class

class NotificationService{
    private NotificationObservable observable;
    private static NotificationService instance = null;
    private List<INotification> notifications = new ArrayList<>();

    public NotificationService(){
        observable = new NotificationObservable();
    }
    public static NotificationService getInstance(){
        if(instance==null){
            instance = new NotificationService();
        }
        return instance;
    }
    // Expose the observable so observers can attach.
    public NotificationObservable getObservable() {
        return observable;
    }

    // Creates a new Notification and notifies observers.
    public void sendNotification(INotification notification) {
        notifications.add(notification);
        observable.setNotification(notification);
    }
}

/*============================
       ConcreteObservers
=============================*/

class Logger implements IObserver{
    private NotificationObservable notificationObservable;

    public Logger() {
        this.notificationObservable = NotificationService.getInstance().getObservable();
        notificationObservable.addObserver(this);
    }

    public Logger(NotificationObservable observable) {
        notificationObservable.addObserver(this);
        this.notificationObservable = observable;
    }

    public void update(){
        System.out.println("Logging New Notification : \n" + notificationObservable.getNotificationContent());
    }
}

/*============================
  Strategy Pattern Components (Concrete Observer 2)
=============================*/
// <<abstract>>
interface INotificationStrategy{
    void sendNotification(String content);
}

class EmailStrategy implements INotificationStrategy{
    private String emailId;
    public EmailStrategy(String emailId){
        this.emailId = emailId;
    }

    @Override
    public void sendNotification(String content){
        System.out.println("Sending email Notification to: " + emailId + "\n" + content);
    }
}
class SMSStrategy implements INotificationStrategy{
    private String mobileNumber;
    public SMSStrategy(String mobileNumber){
        this.mobileNumber = mobileNumber;
    }

    @Override
    public void sendNotification(String content){
        System.out.println("Sending SMS Notification to: " + mobileNumber + "\n" + content);
    }
}

class PopUpStrategy implements INotificationStrategy{
    @Override
    public void sendNotification(String content){
        System.out.println("Sending PopUp Notification to: " +  "\n" + content);
    }
}
class NotificationEngine implements IObserver{
    private NotificationObservable notificationObservable;
    private List<INotificationStrategy> notificationStrategies = new ArrayList<>();

    public NotificationEngine() {
        this.notificationObservable = NotificationService.getInstance().getObservable();
        notificationObservable.addObserver(this);
    }

    public NotificationEngine(NotificationObservable observable) {
        this.notificationObservable = observable;
    }

    public void addNotificationStrategy(INotificationStrategy ns) {
        this.notificationStrategies.add(ns);
    }

    // Can have RemoveNotificationStrategy as well.

    public void update() {
        String notificationContent = notificationObservable.getNotificationContent();
        for (INotificationStrategy strategy : notificationStrategies) {
            strategy.sendNotification(notificationContent);
        }
    }
}


class NotificationSystem {
    public static void main(String[] args) {
        // Create NotificationService.
        NotificationService notificationService = NotificationService.getInstance();

        // Create Logger Observer
        Logger logger = new Logger();
        
        // Create NotificationEngine observers.
        NotificationEngine notificationEngine = new NotificationEngine();
        
        notificationEngine.addNotificationStrategy(new EmailStrategy("random.person@gmail.com"));
        notificationEngine.addNotificationStrategy(new SMSStrategy("+91 9876543210"));
        notificationEngine.addNotificationStrategy(new PopUpStrategy());
        
        INotification notification = new SimpleNotification("Your order has been shipped!");
        notification = new TimeStampDecorator(notification);
        notification = new SignatureDecorator(notification, "Customer Care");
        
        notificationService.sendNotification(notification);
        logger.update(); // To show that it is working.
        
    }
}
