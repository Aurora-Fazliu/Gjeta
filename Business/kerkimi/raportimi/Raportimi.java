package Business.raportimi;

import business.perbashket.Banori;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Raportimi {

    private String kodi;
    private String titulli;
    private String pershkrimi;
    private GjendjaRaportimit gjendja;
    private Kategoria kategoria;
    private Vendndodhja vendndodhja;
    private Banori autori;
    private final List<Fotografia> fotografite = new ArrayList<>();

    protected Raportimi(String titulli, String pershkrimi, Kategoria kategoria,
            Vendndodhja vendndodhja, Banori autori) {
        this.titulli = titulli;
        this.pershkrimi = pershkrimi;
        this.kategoria = kategoria;
        this.vendndodhja = vendndodhja;
        this.autori = autori;
        this.gjendja = GjendjaRaportimit.AKTIV;
    }

    public abstract String lloji();

    public void shtoFoto(Fotografia fotografia) {
        fotografite.add(fotografia);
    }

    public String getKodi() {
        return kodi;
    }

    public void setKodi(String kodi) {
        this.kodi = kodi;
    }

    public String getTitulli() {
        return titulli;
    }

    public String getPershkrimi() {
        return pershkrimi;
    }

    public void setPershkrimi(String pershkrimi) {
        this.pershkrimi = pershkrimi;
    }

    public GjendjaRaportimit getGjendja() {
        return gjendja;
    }

    public void setGjendja(GjendjaRaportimit gjendja) {
        this.gjendja = gjendja;
    }

    public Kategoria getKategoria() {
        return kategoria;
    }

    public Vendndodhja getVendndodhja() {
        return vendndodhja;
    }

    public Banori getAutori() {
        return autori;
    }

    public List<Fotografia> getFotografite() {
        return Collections.unmodifiableList(fotografite);
    }

    @Override
    public String toString() {
        return kodi + " | " + lloji() + " | " + titulli + " | " + kategoria
                + " | " + vendndodhja + " | " + gjendja;
    }
}
