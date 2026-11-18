package Model;

import java.time.LocalDate;

public class OrdemServico {
    
    private int codigoOS;
    private date dataAbertura;
    private int dataPrevisao;
    private String Status;
    private String DescricaoProblema;
    private String tags;
    private float valorEstimado;
    private boolean termoRisco;
    
    public OrdemServico (int codigoOS, int dataAbertura, int dataPrevisao, String Status, String DescricaoProblema, String tags, float valorEstimado, boolean termoRisco) {
        this.codigoOS = codigoOS;
        this.dataAbertura = dataAbertura.LocalDate;
        
    }
    
    
}
