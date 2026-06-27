package patterns.chain;

public class Level2Support extends  SupportHandler{
    @Override
    public void handleRequest(SupportLevel level) {
        if(level == SupportLevel.L2) {
            System.out.println("L2: проблема решена инженером");
        }
        else if (next != null) {
            System.out.println("L2: Не могу обработать " + level + ", передаю дальше...");
            next.handleRequest(level);
        }
    }
}
