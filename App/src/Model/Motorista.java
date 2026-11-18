package Model;

public class Motorista {
    
private String aNomeMotorista;
    private String aCPFMotorista;
    private String aCNHMotorista;
    private String aCategoriaCNH;
    private String aEmailMotorista;

    public Motorista(
          String pNomeMotorista, String pCPFMotorista, String pCNHMotorista,
          String pCategoriaCNH, String pEmailMotorista
     ) {
        this.aNomeMotorista = pNomeMotorista;
        this.aCPFMotorista = pCPFMotorista;
        this.aCNHMotorista = pCNHMotorista;
        this.aCategoriaCNH = pCategoriaCNH;
        this.aEmailMotorista = pEmailMotorista;
    }

    public String getaNomeMotorista() {
        return aNomeMotorista;
    }

    public void setaNomeMotorista(String pNomeMotorista) {
        this.aNomeMotorista = pNomeMotorista;
    }

    public String getaCPFMotorista() {
        return aCPFMotorista;
    }

    public void setaCPFMotorista(String pCPFMotorista) {
        this.aCPFMotorista = pCPFMotorista;
    }

    public String getaCNHMotorista() {
        return aCNHMotorista;
    }

    public void setaCNHMotorista(String pCNHMotorista) {
        this.aCNHMotorista = pCNHMotorista;
    }

    public String getaCategoriaCNH() {
        return aCategoriaCNH;
    }

    public void setaCategoriaCNH(String pCategoriaCNH) {
        this.aCategoriaCNH = pCategoriaCNH;
    }

    public String getaEmailMotorista() {
        return aEmailMotorista;
    }

    public void setaEmailMotorista(String pEmailMotorista) {
        this.aEmailMotorista = pEmailMotorista;
    }

    @Override
    public String toString() {
        return "Nome: " + aNomeMotorista +
               " | CPF: " + aCPFMotorista +
               " | CNH: " + aCNHMotorista +
               " | Categoria: " + aCategoriaCNH +
               " | E-mail: " + aEmailMotorista;
    }
}
