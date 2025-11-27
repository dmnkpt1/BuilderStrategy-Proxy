package ucu.edu.ua.task2;

import java.util.ArrayList;
import java.util.List;

class MailBox {
    private List<MailInfo> infos;
    private MailSender mailSender;

    public MailBox(MailSender mailSender) {
        this.infos = new ArrayList<>();
        this.mailSender = mailSender;
    }

    public void addMailInfo(MailInfo mailInfo) {
        infos.add(mailInfo);
    }

    public void sendAll() {
        for (MailInfo info : infos) {
            mailSender.sendMail(info);
        }
        infos.clear();
    }
}