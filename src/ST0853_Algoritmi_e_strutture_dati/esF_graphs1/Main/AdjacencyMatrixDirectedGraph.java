//package it.unicam.cs.asdl.graphs1;
package ST0853_Algoritmi_e_strutture_dati.esF_graphs1.Main;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Grafo <b>orientato</b> con matrice di adiacenza.
 *
 * <p>La lista {@code nodes} stabilisce una corrispondenza tra indici
 * {@code 0..n-1} e nodi; la cella {@code matrix[i][j]} contiene l'arco
 * orientato da {@code nodes[i]} a {@code nodes[j]}, o {@code null} quando
 * l'arco non esiste. Non usare {@code Double.NaN} per rappresentare l'assenza
 * di un arco: un arco esistente può essere non pesato.</p>
 *
 * <p>Invarianti: matrice quadrata di dimensione {@code nodeCount()};
 * etichette dei nodi distinte; una sola istanza di arco per coppia ordinata;
 * cancellare un nodo richiede di eliminare riga e colonna e di aggiornare gli
 * indici. Le ricerche in una riga costano O(n), l'accesso a una cella O(1).</p>
 *
 * @param <L> tipo delle etichette dei nodi
 */
public class AdjacencyMatrixDirectedGraph<L> extends Graph<L> {
   /**
    * L'ordine della lista assegna gli indici dei nodi nella matrice.
    */
   private final List<GraphNode<L>> nodes = new ArrayList<>();
   /**
    * Una cella nulla significa arco assente.
    */
   private final List<List<GraphEdge<L>>> matrix = new ArrayList<>();
   private int edges = 0;

   /**
    * Costruisce un grafo orientato vuoto.
    */
   public AdjacencyMatrixDirectedGraph() {
   }

   /**
    * {@inheritDoc}
    */
   @Override
   public int nodeCount() {
      return nodes.size();
   }

   /**
    * {@inheritDoc}
    */
   @Override
   public int edgeCount() {
      return edges;
   }

   /**
    * {@inheritDoc}
    */
   @Override
   public boolean isDirected() {
      return true;
   }

   /**
    * {@inheritDoc}
    */
   @Override
   public void clear() {
      nodes.clear();
      matrix.clear();
      edges = 0;
   }

   /**
    * Restituisce una copia dell'insieme dei nodi, non un accesso modificabile
    * alle strutture interne. L'uguaglianza dei nodi si basa sulle etichette.
    */
   @Override
   public Set<GraphNode<L>> getNodes() {
      return new HashSet<>(nodes);
   }

   /**
    * Inserisce un nodo e amplia matrice aggiungendo una colonna a ogni riga
    * esistente e una nuova riga di {@code n+1} celle nulle.
    */
   @Override
   public boolean addNode(GraphNode<L> node) {
      // TO DO: seguire il contratto e le invarianti della Javadoc.
      // I metodi ancora incompleti possono far fallire i test di questa parte.
      if (containsNode(node)) //effettua anche il controllo node==null
         return false;
      nodes.add(node);
      for (List<GraphEdge<L>> edges : matrix) {
         edges.add(null);
      }
      ArrayList<GraphEdge<L>> newEdges = new ArrayList<>();
      for (int i = 0; i < nodes.size(); i++)
         newEdges.add(null);
      matrix.add(newEdges);
      return true;
   }

   /**
    * Rimuove un nodo e tutti gli archi entranti/uscenti, compreso un cappio
    * eventuale, contandolo una sola volta. Gli indici dei nodi successivi
    * cambiano: non conservare gli indici dopo una rimozione.
    */
   @Override
   public boolean removeNode(GraphNode<L> node) {
      // TO DO: seguire il contratto e le invarianti della Javadoc.
      // I metodi ancora incompleti possono far fallire i test di questa parte.
      if (!containsNode(node)) //effettua anche il controllo node==null
         return false;
      int index = nodes.indexOf(node);
      for (List<GraphEdge<L>> edges : matrix) {
         if (edges.get(index) != null)
            this.edges--;
         edges.remove(index);
      }
      for (GraphEdge ge : matrix.get(index)) {
         if (ge != null)
            this.edges--;
      }
      matrix.remove(index);
      nodes.remove(index);
      return true;
   }

   /**
    * {@inheritDoc}
    */
   @Override
   public boolean containsNode(GraphNode<L> node) {
      if (node == null) throw new NullPointerException("Nodo null");
      return nodes.contains(node);
   }

   /**
    * Restituisce il nodo canonico memorizzato, non una nuova istanza.
    */
   @Override
   public GraphNode<L> getNodeOf(L label) {
      // TO DO: seguire il contratto e le invarianti della Javadoc.
      // I metodi ancora incompleti possono far fallire i test di questa parte.
      if (label == null) throw new NullPointerException("Label null");
      for (GraphNode<L> node : nodes) {
         if (node.getLabel().equals(label))
            return node;
      }
      return null;
   }

   /**
    * Restituisce l'indice corrente di un'etichetta, segnalando con IllegalArgumentException un'etichetta assente.
    */
   @Override
   public int getNodeIndexOf(L label) {
      // TO DO: seguire il contratto e le invarianti della Javadoc.
      // I metodi ancora incompleti possono far fallire i test di questa parte.
      if (label == null) throw new NullPointerException("Label null");
      return requireIndex(new GraphNode<>(label));
   }

   /**
    * Restituisce il nodo associato all'indice corrente.
    */
   @Override
   public GraphNode<L> getNodeAtIndex(int i) {
      return nodes.get(i);
   }

   /**
    * Controlla che il nodo esista e ne restituisce la posizione attuale.
    * Usare questo helper per rendere uniformi i controlli negli altri metodi.
    */
   private int requireIndex(GraphNode<L> node) {
      if (node == null) throw new NullPointerException("Nodo null");
      int i = nodes.indexOf(node);
      if (i < 0) throw new IllegalArgumentException("Nodo non presente");
      return i;
   }

   /**
    * Restituisce i successori raggiunti da archi uscenti (scansione di riga).
    */
   @Override
   public Set<GraphNode<L>> getAdjacentNodesOf(GraphNode<L> node) {
      // TO DO: seguire il contratto e le invarianti della Javadoc.
      // I metodi ancora incompleti possono far fallire i test di questa parte.
      if (!containsNode(node)) //effettua anche il controllo node==null
         throw new IllegalArgumentException();
      Set<GraphNode<L>> retSet = new HashSet<>();
      int nodeIndex = requireIndex(node);
      for (GraphEdge edge : matrix.get(nodeIndex)) {
         if (edge != null)
            retSet.add(edge.getNode2());
      }
      return retSet;
   }

   /**
    * Restituisce i predecessori con archi entranti (scansione di colonna).
    */
   @Override
   public Set<GraphNode<L>> getPredecessorNodesOf(GraphNode<L> node) {
      // TO DO: seguire il contratto e le invarianti della Javadoc.
      // I metodi ancora incompleti possono far fallire i test di questa parte.
      if (!containsNode(node)) //effettua anche il controllo node==null
         throw new IllegalArgumentException();
      Set<GraphNode<L>> retSet = new HashSet<>();
      int nodeIndex = requireIndex(node);
      for (List<GraphEdge<L>> gel : matrix) {
         for (GraphEdge<L> edge : gel) {
            if (edge != null && edge.getNode2().equals(node))
               retSet.add(edge.getNode1());
         }
      }
      return retSet;
   }

   /**
    * Un arco orientato {@code (u,v)} si trova nella cella {@code [u][v]}.
    * L'uguaglianza degli archi ignora il peso: un duplicato non sovrascrive
    * il peso dell'arco già esistente.
    */
   @Override
   public boolean addEdge(GraphEdge<L> edge) {
      // TO DO: seguire il contratto e le invarianti della Javadoc.
      // I metodi ancora incompleti possono far fallire i test di questa parte.
      testEdge(edge);
      int idx1 = getNodeIndexOf(edge.getNode1().getLabel());
      int idx2 = getNodeIndexOf(edge.getNode2().getLabel());
      if (matrix.get(idx1).get(idx2) != null)
         return false;
      matrix.get(idx1).set(idx2, edge);
      this.edges++;
      return true;
   }

   /**
    * Rimuove solo la cella orientata richiesta, senza toccare quella opposta.
    */
   @Override
   public boolean removeEdge(GraphEdge<L> edge) {
      // TO DO: seguire il contratto e le invarianti della Javadoc.
      // I metodi ancora incompleti possono far fallire i test di questa parte.
      testEdge(edge);
      List<GraphEdge<L>> gel = matrix.get(getNodeIndexOf(edge.getNode1().getLabel()));
      for (int i = 0; i < gel.size(); i++)
         if (gel.get(i)!=null && gel.get(i).equals(edge)) {
            gel.remove(i);
            this.edges--;
            return true;
         }
      return false;
   }

   /**
    * Cerca una coppia ordinata di estremi nella matrice.
    */
   @Override
   public boolean containsEdge(GraphEdge<L> edge) {
      // TO DO: seguire il contratto e le invarianti della Javadoc.
      // I metodi ancora incompleti possono far fallire i test di questa parte.
      testEdge(edge);
      List<GraphEdge<L>> gel = matrix.get(getNodeIndexOf(edge.getNode1().getLabel()));
      for (GraphEdge<L> ge : gel)
         if (ge != null && ge.equals(edge))
            return true;
      return false;
   }

   /**
    * Restituisce tutte le celle non nulle della matrice.
    */
   @Override
   public Set<GraphEdge<L>> getEdges() {
      // TO DO: seguire il contratto e le invarianti della Javadoc.
      // I metodi ancora incompleti possono far fallire i test di questa parte.
      Set<GraphEdge<L>> retSet = new HashSet<>();
      for (List<GraphEdge<L>> gel : matrix) {
         for (GraphEdge<L> edge : gel) {
            if (edge != null)
               retSet.add(edge);
         }
      }
      return retSet;
   }

   /**
    * Archi uscenti dal nodo: scansione della sua riga.
    */
   @Override
   public Set<GraphEdge<L>> getEdgesOf(GraphNode<L> node) {
      // TO DO: seguire il contratto e le invarianti della Javadoc.
      // I metodi ancora incompleti possono far fallire i test di questa parte.
      if (!containsNode(node)) //effettua anche il controllo node==null
         throw new IllegalArgumentException();
      Set<GraphEdge<L>> retSet = new HashSet<>();
      List<GraphEdge<L>> gel = matrix.get(getNodeIndexOf(node.getLabel()));
      for (GraphEdge<L> edge : gel) {
         if (edge != null)
            retSet.add(edge);
      }
      return retSet;
   }

   /**
    * Archi entranti nel nodo: scansione della sua colonna.
    */
   @Override
   public Set<GraphEdge<L>> getIngoingEdgesOf(GraphNode<L> node) {
      // TO DO: seguire il contratto e le invarianti della Javadoc.
      // I metodi ancora incompleti possono far fallire i test di questa parte.
      if (!containsNode(node)) //effettua anche il controllo node==null
         throw new IllegalArgumentException();
      Set<GraphEdge<L>> retSet = new HashSet<>();
      for (List<GraphEdge<L>> gel : matrix) {
         for (GraphEdge<L> edge : gel) {
            if (edge != null && edge.getNode2().equals(node))
               retSet.add(edge);
         }
      }
      return retSet;
   }

   //===== ROUTINE DI UTILITA` AGGIUNTE =====//

   private void testEdge(GraphEdge<L> edge) {
      if (edge == null)
         throw new NullPointerException();
      if (edge.isDirected() != isDirected())
         throw new IllegalArgumentException();
      GraphNode<L> node1 = edge.getNode1();
      GraphNode<L> node2 = edge.getNode2();
      if (!nodes.contains(node1) || !nodes.contains(node2))
         throw new IllegalArgumentException();
   }


   //===== ROUTINE PER TEST - DA ASTERISCARE =====//

   static void main() {
      AdjacencyMatrixDirectedGraph graph = new AdjacencyMatrixDirectedGraph();
      GraphNode<String> na = new GraphNode<>("A");
      GraphNode<String> nb = new GraphNode<>("B");
      GraphNode<String> nc = new GraphNode<>("C");
      GraphNode<String> nd = new GraphNode<>("D");
      graph.addNode(na);
      graph.addNode(nb);
      System.out.println("Nodi: " + graph.nodeCount() + " - Contains nc: " + graph.containsNode(nc));
      graph.addNode(nc);
      System.out.println("Nodi: " + graph.nodeCount() + " - Contains nc: " + graph.containsNode(nc));
      graph.addNode(nd);
      System.out.println("Nodi: " + graph.nodeCount());
      graph.addEdge(new GraphEdge<>(na, nb, true, 1));
      graph.addEdge(new GraphEdge<>(nb, nc, true, 2));
      graph.addEdge(new GraphEdge<>(na, nd, true, 3));
      graph.addEdge(new GraphEdge<>(nd, nb, true, 3));
      System.out.println("Nodi: " + graph.nodeCount() + " - Edges: " + graph.edgeCount());
      Set<GraphNode> anA = graph.getAdjacentNodesOf(na);
      Set<GraphNode> anB = graph.getAdjacentNodesOf(nb);
      Set<GraphNode> pnB = graph.getPredecessorNodesOf(nb);
      System.out.println("---FINE ---");
   }

}
