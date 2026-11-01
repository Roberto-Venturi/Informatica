//package it.unicam.cs.asdl.esheap;
package ST0853_Algoritmi_e_strutture_dati.es6_heap_sort;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/**
 * Implementazione di un max-heap binario mediante ArrayList.
 * La radice contiene un elemento massimo; elementi uguali sono ammessi.
 * Le operazioni di inserimento ed estrazione ripristinano la proprieta'
 * di heap risalendo o scendendo lungo un cammino dell'albero.
 *
 * @param <E> il tipo degli elementi dello heap, che devono avere un
 *            ordinamento naturale.
 * @author Template: Luca Tesei, Implementation: collettiva
 */
public class MaxHeap<E extends Comparable<E>> {

   /*
    * ArrayList usata come rappresentazione indicizzata dell'albero quasi completo. La radice ha indice 0, diversamente dalle slide teoriche con indice 1.
    */
   private ArrayList<E> heap;

   /**
    * Costruisce uno heap vuoto.
    */
   public MaxHeap() {
      heap = new ArrayList<E>();
   }

   /**
    * Restituisce il numero di elementi nello heap.
    *
    * @return il numero di elementi nello heap
    */
   public int size() {
      return heap.size();
   }

   /**
    * Determina se lo heap è vuoto.
    *
    * @return true se lo heap è vuoto.
    */
   public boolean isEmpty() {
      return heap.isEmpty();
   }

   /**
    * Costruisce un max-heap a partire dagli elementi di una lista.
    * <p>
    * La costruzione può avvenire in due modi: inserendo gli elementi uno alla
    * volta (costo O(n log n) nel caso peggiore), oppure copiandoli nella
    * rappresentazione e applicando heapify dal basso verso l'alto (costo O(n)).
    * Nel secondo caso quasi tutti i nodi sono vicini alle foglie, perciò
    * richiedono discese molto brevi: la somma dei costi è lineare.
    * <p>
    * In questa esercitazione si adotta la strategia degli inserimenti
    * successivi; la costruzione bottom-up compare nella prima fase di HeapSort.
    * Si veda il README per la spiegazione della complessità.
    *
    * @param list lista di elementi
    * @throws NullPointerException se la lista è nulla
    */
   public MaxHeap(List<E> list) {
      if (list.isEmpty())
         throw new NullPointerException("List nullo");
      heap = new ArrayList<E>();
      ListIterator<E> listIterator = list.listIterator();
      E element = listIterator.next();
      heap.add(element);   //posizione il primo elemento dell'heap
      while (listIterator.hasNext()) {
         element = listIterator.next();
         insert(element);
      }
      // Ogni inserimento può costare O(log n): totale O(n log n).
      // La costruzione bottom-up O(n) sarà mostrata in HeapSort.
   }

   /**
    * Inserisce un elemento nello heap
    *
    * @param el l'elemento da inserire
    * @throws NullPointerException se l'elemento è null
    *
    */
   public void insert(E el) {
      if (el == null)
         throw new NullPointerException("el nullo");
      heap.add(el);   //posizione l'elemento in fondo all'heap
      heapify(heap.size() - 1);
   }

   /*
    * Funzione di comodo per calcolare l'indice del figlio sinistro del nodo in
    * posizione i. Si noti che la posizione 0 è significativa e contiene sempre
    * la radice dello heap.
    */
   private int leftIndex(int i) {
      return 2 * i + 1;
   }

   /*
    * Funzione di comodo per calcolare l'indice del figlio destro del nodo in
    * posizione i. Si noti che la posizione 0 è significativa e contiene sempre
    * la radice dello heap.
    */
   private int rightIndex(int i) {
      return 2 * i + 2;
   }

   /*
    * Funzione di comodo per calcolare l'indice del genitore del nodo in
    * posizione i. Si noti che la posizione 0 è significativa e contiene sempre
    * la radice dello heap.
    */
   private int parentIndex(int i) {
      return (i - 1) / 2;
   }

   /**
    * Ritorna l'elemento massimo senza toglierlo.
    *
    * @return l'elemento massimo dello heap oppure null se lo heap è vuoto
    */
   public E getMax() {
      if (heap.isEmpty())
         return null;
      return heap.get(0);
   }

   /**
    * Scambia nello heap i due elementi di cui vengono forniti gli indici
    * @param idx1 indice del primo elemento
    * @param idx2 indice del secondo elemento
    */
   private void heapSwap(int idx1, int idx2) {
      E temp = heap.get(idx1);
      heap.set(idx1, heap.get(idx2));
      heap.set(idx2, temp);
   }

   /**
    * Verifica / ricostruisce la struttura Max-Heap
    *
    * @param elementIdx indice dell'elemento padre da cui partire
    */
   private void maxHeapify(int elementIdx) {
      while (elementIdx < heap.size()) {
         int leftIdx = leftIndex(elementIdx);
         int rightIdx = rightIndex(elementIdx);
         int maxIdx = elementIdx;
         if (leftIdx < heap.size() && heap.get(leftIdx).compareTo(heap.get(elementIdx)) > 0)
            maxIdx = leftIdx;
         if (rightIdx < heap.size() && heap.get(rightIdx).compareTo(heap.get(maxIdx)) > 0)
            maxIdx = rightIdx;
         if (maxIdx != elementIdx) {
            heapSwap(maxIdx, elementIdx);
            elementIdx = maxIdx;
         } else
            break;
      }
   }

   /**
    * Estrae l'elemento massimo dallo heap. Dopo la chiamata tale elemento non
    * è più presente nello heap.
    *
    * @return l'elemento massimo di questo heap oppure null se lo heap è vuoto
    */
   public E extractMax() {
      if (heap.isEmpty())
         return null;
      E retElement = heap.get(0);
      E tempElement = heap.removeLast();
      if (heap.isEmpty())
         return retElement;
      heap.set(0, tempElement);
      maxHeapify(0);
      return retElement;
   }

/*
 * Ricostituisce uno heap a partire dal nodo in posizione i assumendo che i
 * suoi sottoalberi sinistro e destro (se esistono) siano heap.
 */
private void heapify(int i) {
   int fatherIdx = parentIndex(i);
   while (i > 0 && heap.get(fatherIdx).compareTo(heap.get(i)) < 0) {
      heapSwap(fatherIdx, i);
      i = fatherIdx;
      fatherIdx = (i - 1) / 2;
   }
}

/**
 * Accesso protetto alla rappresentazione interna per i test didattici. Non e' una copia: non modificarla dall'esterno, perche' si puo' violare l'invariante di heap.
 *
 * @return la lista interna (riferimento condiviso)
 */
protected ArrayList<E> getHeap() {
   return heap;
}
}
