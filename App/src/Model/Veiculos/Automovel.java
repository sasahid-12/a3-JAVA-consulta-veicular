package Model.Veiculos;	

public class Automovel extends Veiculo {

    private String aCategoriaAutomovel;
    private int aQtdPortas;
    private int aQtdPassageiros;

    public Automovel(
            String pPlacaVeiculo, String pChassiVeiculo, int pAnoVeiculo,
            String pModeloVeiculo, String pCorVeiculo, String pMarcaVeiculo,
            String pCategoriaAutomovel, int pQtdPortas, int pQtdPassageiros) {
        super(pPlacaVeiculo, pChassiVeiculo, pAnoVeiculo, pModeloVeiculo, pCorVeiculo, pMarcaVeiculo);
        this.aCategoriaAutomovel = pCategoriaAutomovel;
        this.aQtdPortas = pQtdPortas;
        this.aQtdPassageiros = pQtdPassageiros;
    }

    public String getaCategoriaAutomovel() {
        return aCategoriaAutomovel;
    }

    public void setaCategoriaAutomovel(String pCategoriaAutomovel) {
        this.aCategoriaAutomovel = pCategoriaAutomovel;
    }

    public int getaQtdPortas() {
        return aQtdPortas;
    }

    public void setaQtdPortas(int pQtdPortas) {
        this.aQtdPortas = pQtdPortas;
    }

    public int getaQtdPassageiros() {
        return aQtdPassageiros;
    }

    public void setaQtdPassageiros(int pQtdPassageiros) {
        this.aQtdPassageiros = pQtdPassageiros;
    }

}
