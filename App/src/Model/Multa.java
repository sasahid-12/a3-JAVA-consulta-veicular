package Model;

public class Multa{

    private String aMotivoMulta;
    private double aValorMulta;

    public Multa(String pMotivoMulta, double pValorMulta)  {
        this.aMotivoMulta = pMotivoMulta;
        this.aValorMulta = pValorMulta;
    }

    public String getaMotivoMulta() {
        return aMotivoMulta;
    }

    public void setaMotivoMulta(String pMotivoMulta) {
        this.aMotivoMulta = pMotivoMulta;
    }

    public double getaValorMulta() {
        return aValorMulta;
    }

    public void setaValorMulta(double pValorMulta) {
        this.aValorMulta = pValorMulta;
    }

    public String toString(){
        return "Motivo: " + aMotivoMulta + 
                "Valor da multa: R$" + aValorMulta;
    }

}
