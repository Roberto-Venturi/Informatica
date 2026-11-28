//package it.unicam.cs.asdl.eshash;
package ST0853_Algoritmi_e_strutture_dati.esC_hash;


/**
 * Eccezione lanciata quando si tenta di inserire un elemento in una tabella
 * hash piena.
 */
public class FullHashTableException extends RuntimeException {

    /**
     * Crea una nuova eccezione con messaggio standard.
     */
    public FullHashTableException() {
        super("Hash table is full");
    }
}
