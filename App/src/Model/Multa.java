package Model;

public class Multa{

    private String aPlacaVeiculo;
    private String aMotivoMulta;
    private double aValorMulta;

    public Multa(String pPlacaVeiculo, String pMotivoMulta, double pValorMulta)  {
        this.aPlacaVeiculo = pPlacaVeiculo;
        this.aMotivoMulta = pMotivoMulta;
        this.aValorMulta = pValorMulta;
    }

    public String getaPlacaVeiculo() {
        return aPlacaVeiculo;
    }

    public void setaPlacaVeiculo(String pPlacaVeiculo) {
        this.aPlacaVeiculo = pPlacaVeiculo;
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
        return 
                "| Placa:" + aPlacaVeiculo +
                "| Motivo: " + aMotivoMulta + 
                "| Valor da multa: R$" + aValorMulta;
    }

}
