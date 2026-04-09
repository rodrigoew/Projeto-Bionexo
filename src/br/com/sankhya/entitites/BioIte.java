package br.com.sankhya.entitites;

import java.math.BigInteger;

public class BioIte {

    BigInteger nucot;
    Integer sequencia;
    BigInteger codprodBio;
    String codprodParc;
    String descrProd;
    String unidadeMedida;
    Integer idUnidadeMedida;
    String marcaFavorita;
    Float vlrUnit;
    String fabricante;
    Integer qtdNeg;
    Float vlrLiq;
    String ncm;
    Float vlrIcms;
    Float vlrIpi;
    Integer codProd;
    String referencia;
    String iva;

    public BioIte() {
    }

    public BioIte(BigInteger nucot, Integer sequencia, BigInteger codprodBio, String codprodParc,
            String descrProd, String unidadeMedida, Integer idUnidadeMedida, String marcaFavorita,
            Integer qtdNeg) {
        this.nucot = nucot;
        this.sequencia = sequencia;
        this.codprodBio = codprodBio;
        this.codprodParc = codprodParc;
        this.descrProd = descrProd;
        this.unidadeMedida = unidadeMedida;
        this.idUnidadeMedida = idUnidadeMedida;
        this.marcaFavorita = marcaFavorita;
        this.qtdNeg = qtdNeg;
    }

    public BioIte(BigInteger nucot, Integer sequencia, BigInteger codprodBio, String codprodParc,
            Float vlrUnit, String fabricante, Integer qtdNeg, Float vlrLiq, String ncm,
            Float vlrIcms, Float vlrIpi, Integer codProd, String referencia, String iva) {
        this.nucot = nucot;
        this.sequencia = sequencia;
        this.codprodBio = codprodBio;
        this.codprodParc = codprodParc;
        this.vlrUnit = vlrUnit;
        this.fabricante = fabricante;
        this.qtdNeg = qtdNeg;
        this.vlrLiq = vlrLiq;
        this.ncm = ncm;
        this.vlrIcms = vlrIcms;
        this.vlrIpi = vlrIpi;
        this.codProd = codProd;
        this.referencia = referencia;
        this.iva = iva;
    }

    public BigInteger getNucot() {
        return nucot;
    }

    public void setNucot(BigInteger nucot) {
        this.nucot = nucot;
    }

    public String getDescrProd() {
        return descrProd;
    }

    public void setDescrProd(String descrProd) {
        this.descrProd = descrProd;
    }

    public String getUnidadeMedida() {
        return unidadeMedida;
    }

    public void setUnidadeMedida(String unidadeMedida) {
        this.unidadeMedida = unidadeMedida;
    }

    public Integer getIdUnidadeMedida() {
        return idUnidadeMedida;
    }

    public void setIdUnidadeMedida(Integer idUnidadeMedida) {
        this.idUnidadeMedida = idUnidadeMedida;
    }

    public String getMarcaFavorita() {
        return marcaFavorita;
    }

    public void setMarcaFavorita(String marcaFavorita) {
        this.marcaFavorita = marcaFavorita;
    }

    public Integer getSequencia() {
        return sequencia;
    }

    public void setSequencia(Integer sequencia) {
        this.sequencia = sequencia;
    }

    public BigInteger getCodprodBio() {
        return codprodBio;
    }

    public void setCodprodBio(BigInteger codprodBio) {
        this.codprodBio = codprodBio;
    }

    public String getCodprodParc() {
        return codprodParc;
    }

    public void setCodprodParc(String codprodParc) {
        this.codprodParc = codprodParc;
    }

    public Float getVlrUnit() {
        return vlrUnit;
    }

    public void setVlrUnit(Float vlrUnit) {
        this.vlrUnit = vlrUnit;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public Integer getQtdNeg() {
        return qtdNeg;
    }

    public void setQtdNeg(Integer qtdNeg) {
        this.qtdNeg = qtdNeg;
    }

    public Float getVlrLiq() {
        return vlrLiq;
    }

    public void setVlrLiq(Float vlrLiq) {
        this.vlrLiq = vlrLiq;
    }

    public String getNcm() {
        return ncm;
    }

    public void setNcm(String ncm) {
        this.ncm = ncm;
    }

    public Float getVlrIcms() {
        return vlrIcms;
    }

    public void setVlrIcms(Float vlrIcms) {
        this.vlrIcms = vlrIcms;
    }

    public Float getVlrIpi() {
        return vlrIpi;
    }

    public void setVlrIpi(Float vlrIpi) {
        this.vlrIpi = vlrIpi;
    }

    public Integer getCodProd() {
        return codProd;
    }

    public void setCodProd(Integer codProd) {
        this.codProd = codProd;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getIva() {
        return iva;
    }

    public void setIva(String iva) {
        this.iva = iva;
    }

    @Override
    public String toString() {
        return "BioIte [nucot=" + nucot + ", sequencia=" + sequencia + ", codprodBio=" + codprodBio
                + ", codprodParc=" + codprodParc + ", descrProd=" + descrProd + ", unidadeMedida="
                + unidadeMedida + ", idUnidadeMedida=" + idUnidadeMedida + ", marcaFavorita="
                + marcaFavorita + ", vlrUnit=" + vlrUnit + ", fabricante=" + fabricante
                + ", qtdNeg=" + qtdNeg + ", vlrLiq=" + vlrLiq + ", ncm=" + ncm + ", vlrIcms="
                + vlrIcms + ", vlrIpi=" + vlrIpi + ", codProd=" + codProd + ", referencia="
                + referencia + ", iva=" + iva + "]";
    }
}