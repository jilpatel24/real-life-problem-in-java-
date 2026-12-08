abstract class Notification{
    abstract void send(String msg); 
}
class EmailNotification extends Notification{
   @Override
   void send(String msg){
    System.out.println("Notification sends by Email,the msg is "+msg);
   }
}
class SMSNotification extends Notification{
  @Override
   void send(String msg){
    System.out.println("Notification sends by SMS,the msg is "+msg);
   }
   public static void main(String[] args) {
       Notification n1 = new EmailNotification();
       Notification n2 = new SMSNotification();
      
       n2.send("Hii , You are selected for our company Jil");
        n1.send("Hello , welcome to our company");
   }
}
