package tp6;

import java.util.ArrayList;

public class CompositeCommand{
   ArrayList<OperationCommand> commands = new ArrayList<>();

   public CompositeCommand()
   {

   }

   public void add(OperationCommand o)
   {
    commands.add(o);
   }

   public void execute()
   {
    for(OperationCommand o : commands)
    {
        o.operate();
    }
   }
}