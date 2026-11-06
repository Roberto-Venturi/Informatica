/**
 *
 */
//package it.unicam.cs.asdl.esheap;
package ST0853_Algoritmi_e_strutture_dati.es6_heap_sort;

import java.util.List;

/**
 * HeapSort in-place su una List con accesso indicizzato e set.
 * La parte iniziale e' un max-heap di dimensione heapSize; la parte finale
 * contiene gli elementi gia' collocati nella posizione definitiva.
 * La costruzione iniziale del max-heap è bottom-up e richiede O(n):
 * heapify può costare O(log n) alla radice, ma i molti nodi vicini alle
 * foglie hanno altezza piccola. La successiva fase di ordinamento richiede
 * O(n log n). Il conteggio dei confronti riguarda le chiamate a compareTo.
 *
 * @param <E> tipo degli elementi, confrontabili secondo l’ordinamento naturale
 * @author Template: Luca Tesei, Implementation: collettiva
 */
public class HeapSort<E extends Comparable<E>> implements SortingAlgorithm<E> {

   int compareCount;

   /**
    * Crea un algoritmo HeapSort privo di stato relativo alle sequenze da ordinare.
    * Ogni invocazione di {@link #sort(List)} opera sulla lista ricevuta.
    */
   public HeapSort() {
      // Nessuno stato da inizializzare: la sequenza è fornita a sort().
   }

   /**
    * Scambia nello heap i due elementi di cui vengono forniti gli indici
    *
    * @param heap List in cui scambiare due elementi
    * @param idx1 indice del primo elemento
    * @param idx2 indice del secondo elemento
    */
   private void heapSwap(List<E> heap, int idx1, int idx2) {
      E temp = heap.get(idx1);
      heap.set(idx1, heap.get(idx2));
      heap.set(idx2, temp);
   }

   /**
    *
    * @param l list to hepify
    * @param elementIdx indice dell'ultimo elemento da considerare
    */
   private void heapifyUp(List<E> l, int elementIdx) {
      while (elementIdx > 0) {
         int parentIdx = (elementIdx - 1) / 2;
         compareCount ++;
         if (l.get(parentIdx).compareTo(l.get(elementIdx)) < 0)
            heapSwap(l, parentIdx, elementIdx);
         elementIdx--;
      }

   }

   @Override
   public SortingAlgorithmResult<E> sort(List<E> l) {
      if (l == null)
         throw new NullPointerException();
      if (l.isEmpty())
         return new SortingAlgorithmResult<>(l, 0);
      // Costruzione del max-heap
      compareCount = 0;
      heapifyUp(l, l.size() -1);
      // Ordinamento
      int elementIdx = l.size() - 1;
      while (elementIdx > 0) {
         heapSwap(l, 0, elementIdx);
         heapifyUp(l, --elementIdx);
      }
      return new SortingAlgorithmResult<>(l, compareCount);

      // Costruire prima il max-heap bottom-up in O(n), applicando
      // heapify dall'ultimo nodo interno fino alla radice; poi eseguire
      // l'ordinamento in O(n log n). La costruzione bottom-up è lineare
      // perché la maggior parte dei nodi è vicina alle foglie.
      // Nota: usare una variante dei metodi della classe
      // MaxHeap in modo da implementare l'algoritmo utilizzando solo un array
      // (arraylist) e alcune variabili locali di appoggio (implementazione
      // cosiddetta "in loco" o "in place", si veda
      // https://it.wikipedia.org/wiki/Algoritmo_in_loco)
   }

   @Override
   public String getName() {
      return "HeapSort";
   }

}
