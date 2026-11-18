package Model;

public class Multa extends Veiculo{

    private String aMotivoMulta;
    private double aValorMulta;

    public Multa(
        String pPlacaVeiculo, String pChassiVeiculo, int pAnoVeiculo, 
        String pModeloVeiculo, String pCorVeiculo, String pMarcaVeiculo,
        String pMotivoMulta, double pValorMulta 
    ) {
        super(pPlacaVeiculo, pChassiVeiculo, pAnoVeiculo, pModeloVeiculo, pCorVeiculo, pMarcaVeiculo);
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

    public String toString() {
        return "Motivo: " + aMotivoMulta +
               " | Valor: " + aValorMulta;
    }

}
