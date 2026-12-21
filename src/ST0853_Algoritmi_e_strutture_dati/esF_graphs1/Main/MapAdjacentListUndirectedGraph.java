//package it.unicam.cs.asdl.graphs1;
package ST0853_Algoritmi_e_strutture_dati.esF_graphs1.Main;


import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Implementazione della classe astratta {@code Graph<L>} che realizza un grafo
 * non orientato. Per la rappresentazione viene usata una variante della
 * rappresentazione a liste di adiacenza. A differenza della rappresentazione
 * standard si usano strutture dati più efficienti per quanto riguarda la
 * complessità in tempo della ricerca se un nodo è presente (pseudocostante, con
 * tabella hash) e se un arco è presente (pseudocostante, con tabella hash). Lo
 * spazio occupato per la rappresentazione risultà tuttavia più grande di quello
 * che servirebbe con la rappresentazione standard.
 * <p>
 * Le liste di adiacenza sono rappresentate con una mappa (implementata con
 * tabelle hash) che associa ad ogni nodo del grafo i nodi adiacenti. In questo
 * modo il dominio delle chiavi della mappa è il set dei nodi, su cui è
 * possibile chiamare il metodo contains per testare la presenza o meno di un
 * nodo. Ad ogni chiave della mappa, cioè ad ogni nodo del grafo, non è
 * associata una lista concatenata dei nodi collegati, ma un set di oggetti
 * della classe {@code GraphEdge<L>} che rappresentano gli archi connessi al nodo: in
 * questo modo la rappresentazione riesce a contenere anche l'eventuale peso
 * dell'arco (memorizzato nell'oggetto della classe {@code GraphEdge<L>}). Per
 * controllare se un arco è presente basta richiamare il metodo contains in
 * questo set. I test di presenza si basano sui metodi equals ridefiniti per
 * nodi e archi nelle classi {@code GraphNode<L>} e {@code GraphEdge<L>}.
 * <p>
 * Questa implementazione lascia non supportate le operazioni di rimozione di nodi e archi e le
 * operazioni indicizzate di ricerca di nodi e archi.
 *
 * @param <L> etichette dei nodi del grafo
 * @author Materiale didattico ASDL
 */
public class MapAdjacentListUndirectedGraph<L> extends Graph<L> {

   /*
    * Le liste di adiacenza sono rappresentate con una mappa. Ogni nodo viene
    * associato con l'insieme degli archi uscenti. Nel caso in cui un nodo non
    * abbia archi uscenti è associato con un insieme vuoto.
    */
   private final Map<GraphNode<L>, Set<GraphEdge<L>>> adjacentLists;

   /**
    * Crea un grafo vuoto.
    */
   public MapAdjacentListUndirectedGraph() {
      // Inizializza la mappa con la mappa vuota
      this.adjacentLists = new HashMap<GraphNode<L>, Set<GraphEdge<L>>>();
   }

   /**
    * Numero di nodi: coincide con il numero delle chiavi nella mappa.
    */
   @Override
   public int nodeCount() {
      // TO DO implementare
      return this.adjacentLists.size();
   }

   /**
    * Numero di archi distinti: un arco non orientato va contato una sola volta, anche se compare in due insiemi.
    */
   @Override
   public int edgeCount() {
      // TO DO implementare
      Set<GraphEdge<L>> edgeSet = new HashSet();
      for (GraphNode<L> node : this.adjacentLists.keySet()) {
         for (GraphEdge<L> edge : this.adjacentLists.get(node)) {
            if (!edgeSet.contains(edge))
               edgeSet.add(edge);
         }
      }
      return edgeSet.size();
   }

   @Override
   public void clear() {
      this.adjacentLists.clear();
   }

   @Override
   public boolean isDirected() {
      // Questa classe implementa grafi non orientati
      return false;
   }

   /**
    * Restituire una copia difensiva: modificare il risultato non deve eliminare chiavi dalla mappa.
    */
   @Override
   public Set<GraphNode<L>> getNodes() {
      // TO DO implementare
      Set<GraphNode<L>> set = new HashSet<GraphNode<L>>();
      set.addAll(this.adjacentLists.keySet());
      return set;
   }

   /**
    * Un nodo isolato va inserito con insieme di archi inizialmente vuoto.
    */
   @Override
   public boolean addNode(GraphNode<L> node) {
      // TO DO implementare
      if (node == null)
         throw new NullPointerException();
      this.adjacentLists.put(node, new HashSet<>());
      return false;
   }

   @Override
   public boolean removeNode(GraphNode<L> node) {
      if (node == null)
         throw new NullPointerException(
               "Tentativo di rimuovere un nodo null");
      throw new UnsupportedOperationException(
            "Rimozione dei nodi non supportata");
   }

   /**
    * Confrontare nodi tramite equals/hashCode, non tramite identità con ==.
    */
   @Override
   public boolean containsNode(GraphNode<L> node) {
      // TO DO implementare
      if (node == null)
         throw new NullPointerException();
      return this.adjacentLists.containsKey(node);
   }

   /**
    * Cercare una etichetta e restituire il nodo memorizzato; non crearne uno nuovo.
    */
   @Override
   public GraphNode<L> getNodeOf(L label) {
      // TO DO implementare
      if (label == null)
         throw new NullPointerException();
      for (GraphNode<L> node : this.adjacentLists.keySet()) {
         if (node.getLabel().equals(label))
            return node;
      }
      return null;
   }

   @Override
   public int getNodeIndexOf(L label) {
      if (label == null)
         throw new NullPointerException(
               "Tentativo di ricercare un nodo con etichetta null");
      throw new UnsupportedOperationException(
            "Ricerca dei nodi con indice non supportata");
   }

   @Override
   public GraphNode<L> getNodeAtIndex(int i) {
      throw new UnsupportedOperationException(
            "Ricerca dei nodi con indice non supportata");
   }

   /**
    * Gli archi sono non orientati: per ogni arco individuare l’altro estremo; un cappio rende il nodo adiacente a sé.
    */
   @Override
   public Set<GraphNode<L>> getAdjacentNodesOf(GraphNode<L> node) {
      // TO DO implementare
      if (node == null)
         throw new NullPointerException();
      if (!this.adjacentLists.containsKey(node))
         throw new IllegalArgumentException();
      Set<GraphNode<L>> nodes = new HashSet<>();
      for (GraphNode<L> gn : this.adjacentLists.keySet()) {
         for (GraphEdge<L> edge : this.adjacentLists.get(gn)) {
            if (node.equals(edge.getNode1()))
               nodes.add(edge.getNode2());
            if (node.equals(edge.getNode2()))
               nodes.add(edge.getNode1());
         }
      }
      return nodes;
   }

   /**
    * Operazione non applicabile a un grafo non orientato.
    */
   @Override
   public Set<GraphNode<L>> getPredecessorNodesOf(GraphNode<L> node) {
      throw new UnsupportedOperationException(
            "Nodi predecessori non definiti per grafi non orientati");
   }

   /**
    * Unire gli insiemi dei bucket evitando il doppio conteggio degli archi.
    */
   @Override
   public Set<GraphEdge<L>> getEdges() {
      // TO DO implementare
      Set<GraphEdge<L>> edges = new HashSet<>();
      for (GraphNode<L> node : this.adjacentLists.keySet()) {
         for (GraphEdge<L> edge : this.adjacentLists.get(node)) {
            if (!edges.contains(edge))
               edges.add(edge);
         }
      }
      return edges;
   }

   /**
    * Controllare orientamento ed estremi prima di inserire lo stesso arco in entrambi i bucket.
    */
   @Override
   public boolean addEdge(GraphEdge<L> edge) {
      // TO DO implementare
      if (edge == null)
         throw new NullPointerException();
      if (edge.isDirected() != isDirected())
         throw new IllegalArgumentException();
      GraphNode<L> node1 = edge.getNode1();
      GraphNode<L> node2 = edge.getNode2();
      if (!this.adjacentLists.containsKey(node1) || !this.adjacentLists.containsKey(node2))
         throw new IllegalArgumentException();
      //Edge ok
      Set<GraphEdge<L>> edges = this.adjacentLists.get(node1);
      if (edges.contains(edge))
         return false;
      edges = this.adjacentLists.get(node2);
      if (edges.contains(edge))
         return false;
      edges.add(edge);
      return true;
   }

   @Override
   public boolean removeEdge(GraphEdge<L> edge) {
      throw new UnsupportedOperationException(
            "Rimozione degli archi non supportata");
   }

   /**
    * L’uguaglianza degli archi non dipende dal peso e ignora l’ordine degli estremi.
    */
   @Override
   public boolean containsEdge(GraphEdge<L> edge) {
      // TO DO implementare
      if (edge == null)
         throw new NullPointerException();
      if (!this.adjacentLists.containsKey(edge.getNode1()) || !this.adjacentLists.containsKey(edge.getNode2()))
         throw new IllegalArgumentException();
      for (GraphNode<L> node : this.adjacentLists.keySet()) {
         for (GraphEdge<L> alEdge : this.adjacentLists.get(node)) {
            if (alEdge.equals(edge))
               return true;
         }
      }
      return false;
   }

   /**
    * Restituire una copia difensiva degli archi incidenti.
    */
   @Override
   public Set<GraphEdge<L>> getEdgesOf(GraphNode<L> node) {
      // TO DO implementare
      if (node == null)
         throw new NullPointerException();
      if (!this.adjacentLists.containsKey(node))
         throw new IllegalArgumentException();
      Set<GraphEdge<L>> retSet = new HashSet<>();
      for (GraphEdge<L> edge : this.adjacentLists.get(node)) {
         retSet.add(new GraphEdge<>(edge.getNode1(), edge.getNode2(), isDirected()));
      }
      for (GraphNode<L> n : this.adjacentLists.keySet()) {
         for (GraphEdge<L> alEdge : this.adjacentLists.get(n)) {
            if (alEdge.getNode1().equals(node) || alEdge.getNode2().equals(node))
               if (!retSet.contains(alEdge))
                  retSet.add(new GraphEdge<>(alEdge.getNode1(), alEdge.getNode2(), isDirected()));
         }
      }
      return retSet;
   }

   @Override
   public Set<GraphEdge<L>> getIngoingEdgesOf(GraphNode<L> node) {
      throw new UnsupportedOperationException(
            "Archi entranti non significativi in un grafo non orientato");
   }

}
