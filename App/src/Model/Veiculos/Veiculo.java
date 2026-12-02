package Model.Veiculos;	

public class Veiculo {

    private String aPlacaVeiculo;
    private String aChassiVeiculo;
    private int aAnoVeiculo;
    private String aModeloVeiculo;
    private String aCorVeiculo;
    private String aMarcaVeiculo;

    public Veiculo(String pPlacaVeiculo, String pChassiVeiculo, int pAnoVeiculo, String pModeloVeiculo,
        String pCorVeiculo, String pMarcaVeiculo) {
        this.aPlacaVeiculo = pPlacaVeiculo;
        this.aChassiVeiculo = pChassiVeiculo;
        this.aAnoVeiculo = pAnoVeiculo;
        this.aModeloVeiculo = pModeloVeiculo;
        this.aCorVeiculo = pCorVeiculo;
        this.aMarcaVeiculo = pMarcaVeiculo;
    }

    public String getaPlacaVeiculo() {
        return aPlacaVeiculo;
    }

    public void setaPlacaVeiculo(String pPlacaVeiculo) {
        this.aPlacaVeiculo = pPlacaVeiculo;
    }

    public String getaChassiVeiculo() {
        return aChassiVeiculo;
    }

    public void setaChassiVeiculo(String pChassiVeiculo) {
        this.aChassiVeiculo = pChassiVeiculo;
    }

    public int getaAnoVeiculo() {
        return aAnoVeiculo;
    }

    public void setaAnoVeiculo(int pAnoVeiculo) {
        this.aAnoVeiculo = pAnoVeiculo;
    }

    public String getaModeloVeiculo() {
        return aModeloVeiculo;
    }

    public void setaModeloVeiculo(String pModeloVeiculo) {
        this.aModeloVeiculo = pModeloVeiculo;
    }

    public String getaCorVeiculo() {
        return aCorVeiculo;
    }

    public void setaCorVeiculo(String pCorVeiculo) {
        this.aCorVeiculo = pCorVeiculo;
    }

    public String getaMarcaVeiculo() {
        return aMarcaVeiculo;
    }

    public void setaMarcaVeiculo(String pMarcaVeiculo) {
        this.aMarcaVeiculo = pMarcaVeiculo;
    }

    public String toString() {
        return "Placa: " + aPlacaVeiculo +
                " | Chassi: " + aChassiVeiculo +
                " | Ano: " + aAnoVeiculo +
                " | Modelo: " + aModeloVeiculo +
                " | Cor: " + aCorVeiculo +
                " | Marca: " + aMarcaVeiculo;
    }

}
