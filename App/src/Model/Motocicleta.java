package Model;

public class Motocicleta extends Veiculo {

    private int aCilindrada;
    private int aCategoriaMoto;

    public Motocicleta(
            String pPlacaVeiculo, String pChassiVeiculo, int pAnoVeiculo,
            String pModeloVeiculo, String pCorVeiculo, String pMarcaVeiculo,
            int pCilindrada, int pCategoriaMoto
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

    public int getaCategoriaMoto() {
        return aCategoriaMoto;
    }

    public void setaCategoriaMoto(int pCategoriaMoto) {
        this.aCategoriaMoto = pCategoriaMoto;
    }
}
