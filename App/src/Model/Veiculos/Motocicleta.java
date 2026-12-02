package Model.Veiculos;	

public class Motocicleta extends Veiculo {

    private int aCilindrada;
    private String aCategoriaMoto;

    public Motocicleta(
            String pPlacaVeiculo, String pChassiVeiculo, int pAnoVeiculo,
            String pModeloVeiculo, String pCorVeiculo, String pMarcaVeiculo,
            int pCilindrada, String pCategoriaMoto
    ) {
        super(pPlacaVeiculo, pChassiVeiculo, pAnoVeiculo, pModeloVeiculo, pCorVeiculo, pMarcaVeiculo);
        this.aCilindrada = pCilindrada;
        this.aCategoriaMoto = pCategoriaMoto;
    }

    public int getaCilindrada() {
        return aCilindrada;
    }

    public void setaCilindrada(int pCilindrada) {
        this.aCilindrada = pCilindrada;
    }

    public String getaCategoriaMoto() {
        return aCategoriaMoto;
    }

    public void setaCategoriaMoto(String pCategoriaMoto) {
        this.aCategoriaMoto = pCategoriaMoto;
    }
}
