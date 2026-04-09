package br.com.sankhya.entitites;

import java.math.BigInteger;

public class BioConfIte {

    private BigInteger nucot;
    private Integer seqitem;
    private BigInteger codprod;
    private String referencia;
    private String descrprod;
    private String fabricante;
    private String marca;
    private String embalagem;
    private Integer qtdemb;
    private String regAnvisa;
    private String codFornecedor;
    private String cprodFornec;

    public BioConfIte() {
    }

    public BioConfIte(BigInteger nucot, Integer seqitem, BigInteger codprod, String referencia,
            String descrprod, String fabricante, String marca, String embalagem, Integer qtdemb,
            String regAnvisa, String codFornecedor, String cprodFornec) {
        this.nucot = nucot;
        this.seqitem = seqitem;
        this.codprod = codprod;
        this.referencia = referencia;
        this.descrprod = descrprod;
        this.fabricante = fabricante;
        this.marca = marca;
        this.embalagem = embalagem;
        this.qtdemb = qtdemb;
        this.regAnvisa = regAnvisa;
        this.codFornecedor = codFornecedor;
        this.cprodFornec = cprodFornec;
    }

    public BigInteger getNucot() {
        return nucot;
    }

    public void setNucot(BigInteger nucot) {
        this.nucot = nucot;
    }

    public Integer getSeqitem() {
        return seqitem;
    }

    public void setSeqitem(Integer seqitem) {
        this.seqitem = seqitem;
    }

    public BigInteger getCodprod() {
        return codprod;
    }

    public void setCodprod(BigInteger codprod) {
        this.codprod = codprod;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getDescrprod() {
        return descrprod;
    }

    public void setDescrprod(String descrprod) {
        this.descrprod = descrprod;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getEmbalagem() {
        return embalagem;
    }

    public void setEmbalagem(String embalagem) {
        this.embalagem = embalagem;
    }

    public Integer getQtdemb() {
        return qtdemb;
    }

    public void setQtdemb(Integer qtdemb) {
        this.qtdemb = qtdemb;
    }

    public String getRegAnvisa() {
        return regAnvisa;
    }

    public void setRegAnvisa(String regAnvisa) {
        this.regAnvisa = regAnvisa;
    }

    public String getCodFornecedor() {
        return codFornecedor;
    }

    public void setCodFornecedor(String codFornecedor) {
        this.codFornecedor = codFornecedor;
    }

    public String getCprodFornec() {
        return cprodFornec;
    }

    public void setCprodFornec(String cprodFornec) {
        this.cprodFornec = cprodFornec;
    }

    @Override
    public String toString() {
        return "BioConfIte [nucot=" + nucot + ", seqitem=" + seqitem + ", codprod=" + codprod
                + ", referencia=" + referencia + ", descrprod=" + descrprod + ", fabricante="
                + fabricante + ", marca=" + marca + ", embalagem=" + embalagem + ", qtdemb="
                + qtdemb + ", regAnvisa=" + regAnvisa + ", codFornecedor=" + codFornecedor
                + ", cprodFornec=" + cprodFornec + "]";
    }
}