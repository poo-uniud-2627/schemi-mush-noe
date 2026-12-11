// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import griglia.Griglia;

/**
 * Il computer che vince se può, altrimenti blocca. Fra le mosse valide sceglie, in quest'ordine:
 * 1. una mossa che vince la partita;
 * 2. se non c'è, una mossa che vince un tris piccolo;
 * 3. se non c'è, una mossa che blocca: una casella dove l'avversario, se ci giocasse lui,
 *    vincerebbe quel tris piccolo;
 * 4. se non c'è, una mossa valida qualunque.
 * Se a un passo le mosse buone sono più di una, ne sceglie una qualunque.
 */
public class VinceOBlocca implements Giocatore {

    @Override
    public Mossa scegli(UltimateTris partita) {
        Mossa m = cercaVincente(partita);
        if (m != null) {
            return m;
        }
        m = cercaVincePiccolo(partita);
        if (m != null) {
            return m;
        }
        m = cercaBlocca(partita);
        if (m != null) {
            return m;
        }
        return primaValida(partita);
        // scrivete qui (e, se vi servono, altri metodi privati)
    }

    private Mossa cercaVincente(UltimateTris partita) {
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        Mossa m = new Mossa(rg, cg, r, c);
                        if (partita.isValida(rg, cg, r, c) && vinceLaPartita(partita, m)){
                            return new Mossa(rg, cg, r, c);
                        }
                    }
                }
            }
        }
        return null;
    }

    private Mossa cercaVincePiccolo(UltimateTris partita) {
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        Mossa m = new Mossa (rg, cg, r, c);
                        if (partita.isValida(rg, cg, r, c) && faTrisPiccolo(partita, m, partita.getTurno())){
                            return new Mossa(rg, cg, r, c);
                        }
                    }
                }
            }
        }
        return null;
    }

    private Mossa cercaBlocca(UltimateTris partita) {
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        Mossa m = new Mossa(rg, cg, r, c);
                        if (partita.isValida(rg, cg, r, c) && faTrisPiccolo(partita, m, partita.getTurno().altro())){
                            return new Mossa(rg, cg, r, c);
                        }
                    }
                }
            }
        }
        return null;
    }

    private Mossa primaValida(UltimateTris partita) {
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (partita.isValida(rg, cg, r, c)){
                            return new Mossa(rg, cg, r, c);
                        }
                    }
                }
            }
        }
        throw new IllegalStateException("nessuna mossa valida: la partita è finita");
    }

    private boolean faTrisPiccolo(UltimateTris partita, Mossa m, Segno chi) {
        Griglia<Segno> copia = new Griglia<>(3, 3);
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Segno x = partita.get(m.rigaGrande(), m.colonnaGrande(), r, c);
                if (x != null) {
                    copia.metti(r, c, x);
                }
            }
        }
        copia.metti(m.riga(), m.colonna(), chi);
        return chi == copia.tris();
    }

    private boolean vinceLaPartita(UltimateTris partita, Mossa m) {
        Segno chi = partita.getTurno();
        if (!faTrisPiccolo(partita, m, chi)) {
            return false;
        }
        Griglia<Segno> copia = new Griglia<>(3, 3);
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Segno v = partita.getVincitore(r, c);
                if (v != null) {
                    copia.metti(r, c, v);
                }
            }
        }
        copia.metti(m.rigaGrande(), m.colonnaGrande(), chi);
        return chi == copia.tris();
    }
}
