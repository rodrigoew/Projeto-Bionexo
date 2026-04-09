package br.com.sankhya.entitites;

import java.math.BigInteger;

public class BioPerIte {

    private BigInteger nucot;
    private Integer seqitem;
    private Integer idPerfProd;
    private String descrPerfProd;

    public BioPerIte() {
    }

    public BioPerIte(BigInteger nucot, Integer seqitem, Integer idPerfProd, String descrPerfProd) {
        this.nucot = nucot;
        this.seqitem = seqitem;
        this.idPerfProd = idPerfProd;
        this.descrPerfProd = descrPerfProd;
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

    public Integer getIdPerfProd() {
        return idPerfProd;
    }

    public void setIdPerfProd(Integer idPerfProd) {
        this.idPerfProd = idPerfProd;
    }

    public String getDescrPerfProd() {
        return descrPerfProd;
    }

    public void setDescrPerfProd(String descrPerfProd) {
        this.descrPerfProd = descrPerfProd;
    }

    @Override
    public String toString() {
        return "BioPerIte [nucot=" + nucot + ", seqitem=" + seqitem + ", idPerfProd=" + idPerfProd
                + ", descrPerfProd=" + descrPerfProd + "]";
    }
}