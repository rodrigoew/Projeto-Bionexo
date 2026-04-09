package br.com.sankhya.entitites;

import java.math.BigInteger;
import java.util.ArrayList;

public class BioConfCab {

    private BigInteger nucot;
    private Integer codparc;
    private ArrayList<BioConfIte> itens;

    public BioConfCab() {
    }

    public BioConfCab(BigInteger nucot, Integer codparc, ArrayList<BioConfIte> itens) {
        this.nucot = nucot;
        this.codparc = codparc;
        this.itens = itens;
    }

    public BigInteger getNucot() {
        return nucot;
    }

    public void setNucot(BigInteger nucot) {
        this.nucot = nucot;
    }

    public Integer getCodparc() {
        return codparc;
    }

    public void setCodparc(Integer codparc) {
        this.codparc = codparc;
    }

    public ArrayList<BioConfIte> getItens() {
        return itens;
    }

    public void setItens(ArrayList<BioConfIte> itens) {
        this.itens = itens;
    }

    @Override
    public String toString() {
        return "BioConfCab [nucot=" + nucot + ", codparc=" + codparc + ", itens=" + itens + "]";
    }
}