public class Aviao {
    String modelo;
    int tamanhoTanqueEmLitros;

    public Aviao() {
    }

    public Aviao(String modelo, int tamanhoTanqueEmLitros) {
        this.modelo = modelo;
        this.tamanhoTanqueEmLitros = tamanhoTanqueEmLitros;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getTamanhoTanqueEmLitros() {
        return tamanhoTanqueEmLitros;
    }

    public void setTamanhoTanqueEmLitros(int tamanhoTanqueEmLitros) {
        this.tamanhoTanqueEmLitros = tamanhoTanqueEmLitros;
    }

    @Override
    public String toString() {
        return "AVIÃO- " +
                "Modelo: '" + modelo + '\'' +
                ", Litros do Tanque: " + tamanhoTanqueEmLitros;
    }
}
