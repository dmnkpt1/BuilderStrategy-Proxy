package ucu.edu.ua.task2;

class MailSender {
    
    public void sendMail(MailInfo mailInfo) {
        Client client = mailInfo.getClient();
        MailStrategy strategy = getStrategy(mailInfo.getMailCode());
        String content = strategy.generate(client);
        String subject = getSubject(mailInfo.getMailCode());
        

        System.out.println("Email sending");
        System.out.println("To: " + client.getName());
        System.out.println("Subject: " + subject);
        System.out.println("Content: " + content);
        System.out.println("Status: super!");
    }

    private MailStrategy getStrategy(MailCode mailCode) {
        return switch (mailCode) {
            case BIRTHDAY -> new BirthdayMailStrategy();
            case GIFT -> new GiftMailStrategy();
        };
    }

    private String getSubject(MailCode mailCode) {
        return switch (mailCode) {
            case BIRTHDAY -> "Happy Birthday!";
            case GIFT -> "Special Gift for You!";
        };
    }
}