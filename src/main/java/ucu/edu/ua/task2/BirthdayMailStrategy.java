package ucu.edu.ua.task2;

class BirthdayMailStrategy implements MailStrategy {
    @Override
    public String generate(Client client) {
        String name = client.getName();
        int age = client.getAge();
        String message = "Happy Birthday, " + name + " with your " + age + "^th birthday";
        return message;
    }
}