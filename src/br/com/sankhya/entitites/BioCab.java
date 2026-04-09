package br.com.sankhya.entitites;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;

public class BioCab {

    private String moeda;
    private BigInteger nucot;
    private String tituloPdc;
    private Integer codparc;
    private String cnpjHosp;
    private String nomeHospital;
    private String contatoHospital;
    private Integer idFormaPag;
    private String formaPag;
    private Float vlrnota;
    private String cidade;
    private String uFCotacao;
    private Date hhVenc;
    private String contatoParc;
    private String EndEntrega;
    private Integer codTPV;
    private String frete;
    private String termo;
    private String diasEntrega;
    private String obs;
    private Date DhVencAnt;
    private ArrayList<BioIte> itens;

    public BioCab() {
    }

    public BioCab(BigInteger nucot, String tituloPdc, String cnpjHosp, String nomeHospital,
            String contatoHospital, Integer idFormaPag, String formaPag, Date hhVenc,
            String contatoParc, ArrayList<BioIte> itens) {
        this.nucot = nucot;
        this.tituloPdc = tituloPdc;
        this.cnpjHosp = cnpjHosp;
        this.nomeHospital = nomeHospital;
        this.contatoHospital = contatoHospital;
        this.idFormaPag = idFormaPag;
        this.formaPag = formaPag;
        this.hhVenc = hhVenc;
        this.contatoParc = contatoParc;
        this.itens = itens;
    }

    public BioCab(BigInteger nucot, String tituloPdc, String cnpjHosp, String nomeHospital,
            String contatoHospital, Integer idFormaPag, String formaPag, String cidade,
            Date hhVenc, String contatoParc, String uFCotacao, String termo,
            ArrayList<BioIte> itens) {
        this.nucot = nucot;
        this.tituloPdc = tituloPdc;
        this.cnpjHosp = cnpjHosp;
        this.nomeHospital = nomeHospital;
        this.contatoHospital = contatoHospital;
        this.idFormaPag = idFormaPag;
        this.formaPag = formaPag;
        this.cidade = cidade;
        this.hhVenc = hhVenc;
        this.contatoParc = contatoParc;
        this.uFCotacao = uFCotacao;
        this.termo = termo;
        this.itens = itens;
    }

    public BioCab(BigInteger nucot, String moeda, Float vlrnota, Date hhVenc, String endEntrega,
            String frete, Integer codTPV, String termo, String diasEntrega, String obs,
            ArrayList<BioIte> itens) {
        this.nucot = nucot;
        this.moeda = moeda;
        this.vlrnota = vlrnota;
        this.hhVenc = hhVenc;
        this.EndEntrega = endEntrega;
        this.frete = frete;
        this.codTPV = codTPV;
        this.termo = termo;
        this.diasEntrega = diasEntrega;
        this.obs = obs;
        this.itens = itens;
    }

    public String getTituloPdc() {
        return tituloPdc;
    }

    public Date getDhVencAnt() {
        return DhVencAnt;
    }

    public void setDhVencAnt(Date dhVencAnt) {
        DhVencAnt = dhVencAnt;
    }

    public String getNomeHospital() {
        return nomeHospital;
    }

    public String getContatoHospital() {
        return contatoHospital;
    }

    public String getMoeda() {
        return moeda;
    }

    public Integer getCodparc() {
        return codparc;
    }

    public String getCidade() {
        return cidade;
    }

    public String getuFCotacao() {
        return uFCotacao;
    }

    public String getTermo() {
        return termo;
    }

    public void setMoeda(String moeda) {
        this.moeda = moeda;
    }

    public void setCodparc(Integer codparc) {
        this.codparc = codparc;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public void setuFCotacao(String uFCotacao) {
        this.uFCotacao = uFCotacao;
    }

    public void setTermo(String termo) {
        this.termo = termo;
    }

    public Integer getIdFormaPag() {
        return idFormaPag;
    }

    public void setIdFormaPag(Integer idFormaPag) {
        this.idFormaPag = idFormaPag;
    }

    public String getFormaPag() {
        return formaPag;
    }

    public void setTituloPdc(String tituloPdc) {
        this.tituloPdc = tituloPdc;
    }

    public void setNomeHospital(String nomeHospital) {
        this.nomeHospital = nomeHospital;
    }

    public void setContatoHospital(String contatoHospital) {
        this.contatoHospital = contatoHospital;
    }

    public void setFormaPag(String formaPag) {
        this.formaPag = formaPag;
    }

    public BigInteger getNucot() {
        return nucot;
    }

    public void setNucot(BigInteger nucot) {
        this.nucot = nucot;
    }

    public String getCnpjHosp() {
        return cnpjHosp;
    }

    public void setCnpjHosp(String cnpjHosp) {
        this.cnpjHosp = cnpjHosp;
    }

    public Float getVlrnota() {
        return vlrnota;
    }

    public void setVlrnota(Float vlrnota) {
        this.vlrnota = vlrnota;
    }

    public Date getHhVenc() {
        return hhVenc;
    }

    public void setHhVenc(Date hhVenc) {
        this.hhVenc = hhVenc;
    }

    public String getContatoParc() {
        return contatoParc;
    }

    public void setContatoParc(String contatoParc) {
        this.contatoParc = contatoParc;
    }

    public String getEndEntrega() {
        return EndEntrega;
    }

    public void setEndEntrega(String endEntrega) {
        EndEntrega = endEntrega;
    }

    public Integer getCodTPV() {
        return codTPV;
    }

    public void setCodTPV(Integer codTPV) {
        this.codTPV = codTPV;
    }

    public String getFrete() {
        return frete;
    }

    public void setFrete(String frete) {
        this.frete = frete;
    }

    public ArrayList<BioIte> getItens() {
        return itens;
    }

    public void setItens(ArrayList<BioIte> itens) {
        this.itens = itens;
    }

    public String getDiasEntrega() {
        return diasEntrega;
    }

    public void setDiasEntrega(String diasEntrega) {
        this.diasEntrega = diasEntrega;
    }

    public String getObs() {
        return obs;
    }

    public void setObs(String obs) {
        this.obs = obs;
    }

    @Override
    public String toString() {
        return "BioCab [moeda=" + moeda + ", nucot=" + nucot + ", tituloPdc=" + tituloPdc
                + ", codparc=" + codparc + ", cnpjHosp=" + cnpjHosp + ", nomeHospital="
                + nomeHospital + ", contatoHospital=" + contatoHospital + ", idFormaPag="
                + idFormaPag + ", formaPag=" + formaPag + ", vlrnota=" + vlrnota + ", cidade="
                + cidade + ", uFCotacao=" + uFCotacao + ", hhVenc=" + hhVenc + ", contatoParc="
                + contatoParc + ", EndEntrega=" + EndEntrega + ", codTPV=" + codTPV + ", frete="
                + frete + ", termo=" + termo + ", diasEntrega=" + diasEntrega + ", obs=" + obs
                + ", DhVencAnt=" + DhVencAnt + ", itens=" + itens + "]";
    }
}