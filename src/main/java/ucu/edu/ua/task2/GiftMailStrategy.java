package ucu.edu.ua.task2;

public class GiftMailStrategy implements MailStrategy {
    @Override
    public String generate(Client client) {

        String name = client.getName();
        String text = "Take this gift from us!";

        if (client.getSex() == Gender.MALE) {
            String correct_name = "Dear Mr. " + name;
            return correct_name + text;
        } else {
            String correct_name_w = "Dear Ms. " + name;
            return correct_name_w + text;
        }
    }
}
