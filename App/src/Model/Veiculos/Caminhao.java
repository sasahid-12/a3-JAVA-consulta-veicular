package Model.Veiculos;	

public class Caminhao extends Veiculo {
    
    private int aCapacidadeCarga;
    private int aQtdEixos;
    private String aTipoCarroceria;

    public Caminhao(
        String pPlacaVeiculo, String pChassiVeiculo, int pAnoVeiculo,
        String pModeloVeiculo, String pCorVeiculo, String pMarcaVeiculo,
        int pCapacidadeCarga, int pQtdEixos, String pTipoCarroceria
    ) {
        super(pPlacaVeiculo, pChassiVeiculo, pAnoVeiculo, pModeloVeiculo, pCorVeiculo, pMarcaVeiculo);
        this.aCapacidadeCarga = pCapacidadeCarga;
        this.aQtdEixos = pQtdEixos;
        this.aTipoCarroceria = pTipoCarroceria;
    }

    public int getaCapacidadeCarga() {
        return aCapacidadeCarga;
    }

    public void setaCapacidadeCarga(int pCapacidadeCarga) {
        this.aCapacidadeCarga = pCapacidadeCarga;
    }

    public int getaQtdEixos() {
        return aQtdEixos;
    }

    public void setaQtdEixos(int pQtdEixos) {
        this.aQtdEixos = pQtdEixos;
    }

    public String getaTipoCarroceria() {
        return aTipoCarroceria;
    }

    public void setaTipoCarroceria(String pTipoCarroceria) {
        this.aTipoCarroceria = pTipoCarroceria;
    }

}
