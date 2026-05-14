package adapter.ex1;

public class MessageAdapter implements ModernMessageSender{
    private OldMessageSender oldMessageSender;

    public MessageAdapter(OldMessageSender oldMessageSender) {
        this.oldMessageSender = oldMessageSender;
    }

    @Override
    public void sendMessage(String message, String recipient) {
        String[] messageData = {message, recipient};
        int result = oldMessageSender.send(messageData);
        if (result != 1) {
            System.out.println("Fail to Send Message");
        }
    }
}
