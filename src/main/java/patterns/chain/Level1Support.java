package patterns.chain;

public class Level1Support extends  SupportHandler{
    @Override
    public void handleRequest(SupportLevel level) {
        if (level == SupportLevel.L1) {
            System.out.println("L1: Проблема решена оператором");
        }
        else if (next != null) {
            System.out.println("L1: Не могу обработать " + level + ", передаю дальше...");
            next.handleRequest(level);
        }
    }
}
