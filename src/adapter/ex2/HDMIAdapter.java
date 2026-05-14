package adapter.ex2;

public class HDMIAdapter implements DisplayAdapter{
    private HBMI hbmi;
    private int resolution;

    public HDMIAdapter(HBMI hbmi, int resolution) {
        this.hbmi = hbmi;
        this.resolution = resolution;
    }

    @Override
    public void display() {
        hbmi.connectionHdmiCable(resolution);

    }
}
