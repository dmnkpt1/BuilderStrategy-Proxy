package ucu.edu.ua.task2;

public class Main {
    public static void main(String[] args) {

        Client client1 = new Client("Sonya", 18, Gender.FEMALE);
        Client client2 = new Client("Den", 30, Gender.MALE);

        MailSender sender = new MailSender(); 
        MailBox mailBox = new MailBox(sender);

        mailBox.addMailInfo(new MailInfo(client1, MailCode.BIRTHDAY));
        mailBox.addMailInfo(new MailInfo(client2, MailCode.GIFT));

        mailBox.sendAll();
    }
}