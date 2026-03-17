package br.com.fiap.soap.model;
import javax.xml.bind.annotation.XmlRootElement;
@XmlRootElement
public class SubstracaoResponse {
    private int resultado;
    public SubstracaoResponse() {}
    public SubstracaoResponse(int resultado) {
        this.resultado = resultado;
    }
    public int getResultado() {
        return resultado;
    }
    public void setResultado(int resultado) {
        this.resultado = resultado;
    }
}
