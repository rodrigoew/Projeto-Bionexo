package br.com.sankhya.entitites;

public class Empresas {

    private Integer codemp;
    private String nomeemp;
    private String cnpj;
    private String inscrEstadual;

    public Empresas() {
    }

    public Empresas(Integer codemp, String nomeemp, String cnpj, String inscrEstadual) {
        this.codemp = codemp;
        this.nomeemp = nomeemp;
        this.cnpj = cnpj;
        this.inscrEstadual = inscrEstadual;
    }

    public Integer getCodemp() {
        return codemp;
    }

    public void setCodemp(Integer codemp) {
        this.codemp = codemp;
    }

    public String getNomeemp() {
        return nomeemp;
    }

    public void setNomeemp(String nomeemp) {
        this.nomeemp = nomeemp;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getInscrEstadual() {
        return inscrEstadual;
    }

    public void setInscrEstadual(String inscrEstadual) {
        this.inscrEstadual = inscrEstadual;
    }

    @Override
    public String toString() {
        return "Empresas [codemp=" + codemp + ", nomeemp=" + nomeemp + ", cnpj=" + cnpj
                + ", inscrEstadual=" + inscrEstadual + "]";
    }
}