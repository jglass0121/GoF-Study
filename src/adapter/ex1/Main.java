package adapter.ex1;

public class Main {
    public static void main(String[] args) {
        OldMessageSystem oldMessageSystem = new OldMessageSystem();
        MessageAdapter adapter = new MessageAdapter(oldMessageSystem);

        adapter.sendMessage("Hello, World","jac@df");

    }
}
