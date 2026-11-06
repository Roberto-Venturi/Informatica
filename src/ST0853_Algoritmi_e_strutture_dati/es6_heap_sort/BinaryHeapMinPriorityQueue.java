//package it.unicam.cs.asdl.esheap;
package ST0853_Algoritmi_e_strutture_dati.es6_heap_sort;

import java.util.ArrayList;
import java.util.NoSuchElementException;

// ATTENZIONE: è vietato includere import a pacchetti che non siano della Java SE

/**
 * Implementazione di una coda con priorità minima (min-priority queue)
 * tramite heap binario.
 * <p>Obiettivo didattico: ottenere O(log n) per decreasePriority usando
 * la handle come indice diretto, senza ricerche lineari nell'ArrayList.
 * Gli scambi devono aggiornare le handle di entrambi gli elementi.
 * Dopo estrazione e clear, invalidare le handle rimosse con -1.
 * Non inserire due volte la stessa istanza; utilizzare priorità finite.
 * <p>
 * Gli elementi inseriti nella coda devono implementare l'interfaccia
 * {@link PriorityQueueElement}, che permette di:
 * <ul>
 *   <li>leggere e modificare la priorità dell'elemento;</li>
 *   <li>leggere e modificare la <b>handle</b> dell'elemento.</li>
 * </ul>
 *
 * <h2>Handle e complessità</h2>
 * La handle è un intero che rappresenta l'indice dell'elemento all'interno
 * della struttura dati che rappresenta lo heap (in questo caso una
 * {@link ArrayList}).
 * <p>
 * La handle è fondamentale per implementare in tempo logaritmico
 * l'operazione {@link #decreasePriority(PriorityQueueElement, double)}:
 * senza la handle sarebbe necessario cercare linearmente l'elemento
 * nello heap, ottenendo una complessità O(n).
 *
 * <h2>Rappresentazione dello heap</h2>
 * Lo heap è rappresentato tramite una {@link ArrayList} che utilizza
 * tutte le posizioni disponibili; la radice dello heap si trova
 * in posizione 0.
 *
 * @author Luca Tesei (template)
 */
public class BinaryHeapMinPriorityQueue {

   /*
    * ArrayList per la rappresentazione dello heap binario.
    * La radice dello heap si trova in posizione 0.
    *
    * Per un nodo in posizione i:
    * - il padre si trova in posizione (i - 1) / 2
    * - il figlio sinistro si trova in posizione 2*i + 1
    * - il figlio destro si trova in posizione 2*i + 2
    */
   private ArrayList<PriorityQueueElement> heap;

   /**
    * Crea una coda con priorità minima vuota.
    */
   public BinaryHeapMinPriorityQueue() {
      this.heap = new ArrayList<PriorityQueueElement>();
   }

   /*
    * Funzione di comodo per calcolare l'indice del figlio sinistro del nodo in
    * posizione i. Si noti che la posizione 0 è significativa e contiene sempre
    * la radice dello heap.
    */
   private int leftChildIdx(int i) {
      return 2 * i + 1;
   }

   /*
    * Funzione di comodo per calcolare l'indice del figlio destro del nodo in
    * posizione i. Si noti che la posizione 0 è significativa e contiene sempre
    * la radice dello heap.
    */
   private int rightChildIdx(int i) {
      return 2 * i + 2;
   }

   /*
    * Funzione di comodo per calcolare l'indice del genitore del nodo in
    * posizione i. Si noti che la posizione 0 è significativa e contiene sempre
    * la radice dello heap.
    */
   private int parentIdx(int i) {
      return (i - 1) / 2;
   }

   /**
    * Scambia nello heap i due elementi di cui vengono forniti gli indici
    *
    * @param idx1 indice del primo elemento
    * @param idx2 indice del secondo elemento
    */
   private void heapSwap(int idx1, int idx2) {
      PriorityQueueElement temp1 = heap.get(idx1);
      PriorityQueueElement temp2 = heap.get(idx2);
      int tmpHdl = temp1.getHandle();
      temp1.setHandle(temp2.getHandle());
      temp2.setHandle(tmpHdl);
      heap.set(idx1, temp2);
      heap.set(idx2, temp1);
   }

   /*
    * Ricostituisce il min-heap a partire dal nodo in posizione i assumendo che i
    * suoi sottoalberi sinistro e destro (se esistono) siano heap.
    */
   private void heapifyUp(int i) {
      int fatherIdx = parentIdx(i);
      while (i > 0 && heap.get(fatherIdx).getPriority() > heap.get(i).getPriority()) {
         heapSwap(fatherIdx, i);
         i = fatherIdx;
         fatherIdx = parentIdx(i);
      }
   }

   /**
    * Verifica / ricostruisce la struttura Min-Heap
    */
   private void heapifyDown() {
      int elementIdx = 0;
      while (elementIdx < heap.size()) {
         int leftIdx = leftChildIdx(elementIdx);
         int rightIdx = rightChildIdx(elementIdx);
         int minIdx = elementIdx;
         if (leftIdx < heap.size() && heap.get(leftIdx).getPriority() < heap.get(elementIdx).getPriority())
            minIdx = leftIdx;
         if (rightIdx < heap.size() && heap.get(rightIdx).getPriority() < heap.get(minIdx).getPriority())
            minIdx = rightIdx;
         if (minIdx != elementIdx) {
            heapSwap(minIdx, elementIdx);
            elementIdx = minIdx;
         } else
            break;
      }
   }

   /**
    * Inserisce un elemento in questa coda con priorità minima.
    * <p>
    * La priorità corrente dell'elemento viene utilizzata per
    * posizionarlo correttamente nello heap.
    * <p>
    * La handle dell'elemento deve essere impostata e mantenuta
    * coerente con la sua posizione nello heap.
    *
    * @param element l'elemento da inserire
    * @throws NullPointerException se l'elemento passato è null
    */
   public void insert(PriorityQueueElement element) {
      element.setHandle(heap.size());
      heap.add(element);
      heapifyUp(heap.size() - 1);
   }

   /**
    * Restituisce (senza estrarlo) l'elemento minimo attualmente presente
    * in questa coda con priorità minima.
    * <p>
    * Questa operazione non modifica lo heap.
    *
    * @return l'elemento con priorità minima
    * @throws NoSuchElementException se la coda è vuota
    */
   public PriorityQueueElement minimum() {
      return heap.getFirst();
   }

   /**
    * Estrae e restituisce l'elemento minimo da questa coda con priorità minima.
    * <p>
    * Dopo l'estrazione, lo heap deve essere aggiornato per ripristinare
    * la proprietà di min-heap e le handle degli elementi eventualmente
    * spostati devono essere aggiornate coerentemente.
    *
    * @return l'elemento minimo
    * @throws NoSuchElementException se la coda è vuota
    */
   public PriorityQueueElement extractMinimum() {
      if (heap.isEmpty())
         throw new NoSuchElementException();
      PriorityQueueElement retElement = heap.get(0);
      PriorityQueueElement tempElement = heap.removeLast();
      if (heap.isEmpty())
         return retElement;
      tempElement.setHandle(0);
      heap.set(0, tempElement);
      heapifyDown();
      return retElement;
   }

   /**
    * Diminuisce la priorità associata a un elemento presente in questa
    * coda con priorità minima.
    * <p>
    * Dopo l'aggiornamento della priorità, la posizione dell'elemento
    * nello heap deve essere modificata di conseguenza: l'elemento
    * potrebbe risalire fino alla radice.
    *
    * <h4>Vincolo di complessità</h4>
    * Questo metodo <b>non deve</b> cercare linearmente l'elemento nello heap.
    * L'elemento deve essere individuato esclusivamente tramite la sua handle,
    * ottenendo così un tempo di accesso O(1) e una complessità complessiva
    * O(log n).
    *
    * @param element     l'elemento di cui diminuire la priorità (deve essere presente nella coda)
    * @param newPriority la nuova priorità da assegnare all'elemento
    * @throws NoSuchElementException   se l'elemento non è presente nella coda
    * @throws IllegalArgumentException se la nuova priorità non è strettamente minore
    *                                  della priorità corrente dell'elemento
    */
   public void decreasePriority(PriorityQueueElement element, double newPriority) {
      if (element == null)
         throw new IllegalArgumentException();
      if (element.getHandle() < 0 || element.getHandle() >= heap.size())
         throw new NoSuchElementException();
      PriorityQueueElement heapElement = heap.get(element.getHandle());
      if (heapElement.getPriority() != element.getPriority())
         throw new NoSuchElementException();
      if (heapElement.getPriority() <= newPriority)
         throw new IllegalArgumentException();
      heapElement.setPriority(newPriority);
      heapifyUp(heapElement.getHandle());
   }

   /**
    * Determina se questa coda con priorità è vuota.
    *
    * @return true se la coda è vuota, false altrimenti
    */
   public boolean isEmpty() {
      return heap.isEmpty();
   }

   /**
    * Restituisce il numero di elementi attualmente presenti nella coda.
    *
    * @return la dimensione corrente della coda
    */
   public int size() {
      return this.heap.size();
   }

   /**
    * Rimuove tutti gli elementi da questa coda con priorità minima.
    * Dopo questa operazione la coda risulta vuota.
    */
   public void clear() {
      this.heap.clear();
   }

   /*
    * Inserire eventuali metodi privati per fini di implementazione.
    *
    * Suggerimento:
    * - swap(int i, int j)
    * - heapifyUp(int i)
    * - heapifyDown(int i)
    *
    * ATTENZIONE: tutti i metodi che spostano elementi nello heap
    * devono aggiornare correttamente anche le handle degli elementi coinvolti.
    */
}