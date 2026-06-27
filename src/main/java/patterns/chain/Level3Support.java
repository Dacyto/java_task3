package patterns.chain;

public class Level3Support extends  SupportHandler{
    @Override
    public void handleRequest(SupportLevel level) {
        if (level == SupportLevel.L3) {
            System.out.println("L3: Проблема решена старшим инженером");
        }
        else {
            System.out.println("L3: Не могу обработать " + level + ", никто не может помочь");
        }
    }
}
