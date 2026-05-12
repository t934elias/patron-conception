package tp6;

public class Main {
    
    public static void main(String[] args) {
        Value v1 = new Value(5);
        PlusCommand p1 = new PlusCommand(v1, 1);
        PlusCommand p2 = new PlusCommand(v1, 2);
        PlusCommand p3 = new PlusCommand(v1, 3);
        
        CommandHandler handler = new CommandHandler();

        handler.handle(p1);
        System.err.println(v1.getValue());

        handler.handle(p2);
        System.err.println(v1.getValue());

        handler.handle(p3);
        System.err.println(v1.getValue());

        handler.undo();
        System.err.println(v1.getValue());
        handler.undo();
        System.err.println(v1.getValue());

        handler.redo();
        System.err.println(v1.getValue());

        Value v2 = new Value(0);
        CompositeCommand c1 = new CompositeCommand();
        c1.add(new PlusCommand(v2, 3));
        c1.add(new MinusCommand(v2, 5));
        c1.execute();
        System.err.println(v2.getValue());
    }
}