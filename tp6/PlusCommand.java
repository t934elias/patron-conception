package tp6;

public class PlusCommand implements OperationCommand{

    private Value value;
    private double plusValue;

    public PlusCommand(Value value, double plusValue)
    {
        this.value = value;
        this.plusValue = plusValue;
    }

    @Override
    public void operate()
    {
        double valeur = value.getValue();
        value.setValue( valeur + plusValue);
    }

    @Override
    public void compensate()
    {
        double valeur = value.getValue();
        value.setValue( valeur - plusValue);
    }
}