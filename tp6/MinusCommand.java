package tp6;

public class MinusCommand implements OperationCommand{

    private Value value;
    private double minusValue; 

    public MinusCommand(Value value, double minusValue)
    {
        this.value = value;
        this.minusValue = minusValue;
    }

    @Override
    public void operate()
    {
        double valeur = value.getValue();
        value.setValue( valeur - minusValue);
    }

    @Override
    public void compensate()
    {
        double valeur = value.getValue();
        value.setValue( valeur + minusValue);
    }
}