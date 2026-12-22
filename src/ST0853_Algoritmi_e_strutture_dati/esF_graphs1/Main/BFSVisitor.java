//package it.unicam.cs.asdl.graphs1;
package ST0853_Algoritmi_e_strutture_dati.esF_graphs1.Main;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

/**
 * Visita in ampiezza (BFS, Breadth-First Search) di un {@link Graph}.
 *
 * <p>La BFS parte da un nodo sorgente e visita soltanto i nodi da esso
 * raggiungibili. Su un grafo non orientato percorre gli archi in entrambi i
 * versi; su un grafo orientato segue esclusivamente gli archi uscenti,
 * attraverso {@link Graph#getAdjacentNodesOf(GraphNode)}.</p>
 *
 * <p>La visita usa i metadati <em>mutabili</em> dei {@link GraphNode} già
 * memorizzati nel grafo: {@code color}, {@code integerDistance} e
 * {@code previous}. Non modifica nodi, archi o etichette del grafo.
 * Non tiene conto dei pesi degli archi: la distanza è il numero minimo di
 * archi percorsi, non la somma dei pesi (per questo si studierà Dijkstra).</p>
 *
 * <p>La coda contiene i nodi scoperti (grigi) ma non ancora completati;
 * ogni nodo entra nella coda una sola volta. Il metodo {@link #visitNode}
 * viene chiamato <strong>alla fine</strong> dell'elaborazione di un nodo,
 * quando questo passa da grigio a nero. L'ordine di visita può dipendere
 * dall'ordine di iterazione degli insiemi delle adiacenze.</p>
 *
 * @param <L> tipo delle etichette dei nodi
 */
public class BFSVisitor<L> {

   //mettendo DEBUGMODE=false non vengono compilate le righe di debug in quanto dead code
   private static final boolean DEBUGMODE = false;

   /**
    * Costruisce un visitatore senza stato di visita iniziale.
    */
   public BFSVisitor() {
   }

   /**
    * Esegue una BFS a partire dalla sorgente.
    *
    * <p>Prima della visita inizializzare <strong>tutti</strong> i nodi a
    * bianco, distanza -1 e predecessore null. Poi colorare di grigio la
    * sorgente e assegnarle distanza 0. I nodi irraggiungibili rimangono
    * bianchi, con distanza -1 e predecessore null.</p>
    *
    * <p>Per un nodo raggiunto da un arco uscente, la prima scoperta fissa
    * il predecessore e una distanza pari a quella del nodo corrente più 1.
    * Un nodo già grigio o nero non deve essere reinserito in coda.</p>
    *
    * <p>Attenzione: due oggetti {@code GraphNode} possono essere uguali
    * perché hanno la stessa etichetta, pur essendo istanze distinte.
    * I metadati vanno aggiornati sui nodi <em>memorizzati nel grafo</em>,
    * non su un eventuale oggetto equivalente fornito dal chiamante.</p>
    *
    * @param g      grafo su cui eseguire la visita
    * @param source sorgente, presente nel grafo (anche per equivalenza di etichetta)
    * @throws NullPointerException     se {@code g} o {@code source} è null
    * @throws IllegalArgumentException se la sorgente non appartiene al grafo
    */
   public void BFSVisit(Graph<L> g, GraphNode<L> source) {
      // TO DO BFS: implementare la visita in ampiezza con una coda FIFO.
      // 1. Validare grafo e sorgente, recuperando il nodo canonico nel grafo.
      if (g == null)
         throw new NullPointerException("Graph is null");
      if (source == null)
         throw new NullPointerException("Source is null");
      GraphNode gSource = g.getNodeOf(source.getLabel());
      if (gSource == null)
         throw new IllegalArgumentException("Graph does not contain node " + source);
      // 2. Inizializzare colori, distanze intere e predecessori di tutti i nodi.
      if (DEBUGMODE)
         System.out.print("Start visit of Graph [");
      Set<GraphNode<L>> gnSet = g.getNodes();
      for (GraphNode<L> node : gnSet) {
         if (DEBUGMODE)
            System.out.print(node.getLabel() + ", ");
         node.setColor(GraphNode.COLOR_WHITE);
         node.setIntegerDistance(-1);
         node.setPrevious(null);
      }
      if (DEBUGMODE)
         System.out.println("]");
      // 3. Scoprire la sorgente (grigio, distanza 0), quindi accodarla.
      Queue<GraphNode<L>> queue = new LinkedList<>();
      gSource.setColor(GraphNode.COLOR_GREY);
      gSource.setIntegerDistance(0);
      queue.add(gSource);
      // 4. Estrarre i nodi in FIFO; scoprire e accodare solo i vicini bianchi.
      while (!queue.isEmpty()) {
         GraphNode<L> node = queue.poll();
         Set<GraphNode<L>> nearNodes = g.getAdjacentNodesOf(node);
         for (GraphNode<L> nearNode : nearNodes) {
            nearNode = g.getNodeOf(nearNode.getLabel()); //il nodo del grafo con la stessa label
            if (nearNode.getColor() == GraphNode.COLOR_WHITE) {
               nearNode.setColor(GraphNode.COLOR_GREY);
               nearNode.setIntegerDistance(node.getIntegerDistance() + 1);
               nearNode.setPrevious(node);
               queue.add(nearNode);
            }
         }
         // 5. Alla fine dell'elaborazione: colore nero e visitNode(nodo).
         node.setColor(GraphNode.COLOR_BLACK);
         visitNode(node);
      }
      // Non ordinare arbitrariamente i vicini: i test non impongono
      // un particolare ordine tra nodi dello stesso livello.
   }

   /**
    * Punto di estensione della visita: invocato una volta per ogni nodo
    * raggiungibile, <strong>dopo</strong> che sono stati esaminati tutti i
    * suoi vicini e il suo colore è diventato nero.
    *
    * <p>L'implementazione di base non esegue azioni. Una sottoclasse può
    * ridefinire il metodo, per esempio per registrare i nodi visitati.
    * Non modificare la struttura del grafo durante una visita.</p>
    *
    * @param node nodo di cui si è completata l'elaborazione
    */
   public void visitNode(GraphNode<L> node) {
      // Hook intenzionalmente vuoto: il comportamento si personalizza tramite override.
      if (DEBUGMODE)
         System.out.println("Visiting node " + node.getLabel());
   }
}
