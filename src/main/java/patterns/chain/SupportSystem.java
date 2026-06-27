package patterns.chain;

public class SupportSystem {
    private SupportHandler chain;

    public SupportSystem() {
        SupportHandler l1 = new Level1Support();
        SupportHandler l2 = new Level2Support();
        SupportHandler l3 = new Level3Support();

        l1.setNext(l2);
        l2.setNext(l3);

        this.chain = l1;
    }

    public void handleRequest(SupportLevel level) {
        chain.handleRequest(level);
    }
}
