//package it.unicam.cs.asdl.esdp;
package ST0853_Algoritmi_e_strutture_dati.esB_dynamic_programming;


/**
 * Allineamento GLOBALE di due stringhe: tutte le posizioni di entrambe le
 * stringhe devono comparire nell'allineamento (eventualmente contro gap).
 * <p>Il punteggio è +1 per match, -1 per mismatch e -1 per gap.
 * La funzione S(i,j) è il MASSIMO punteggio sui prefissi x[0..i) e
 * y[0..j). I casi base sono S(i,0)=-i e S(0,j)=-j.
 * Per i,j>0 si sceglie il massimo tra diagonale + match/mismatch,
 * alto -1, sinistra -1. A differenza di EditDistanceSolver, qui si
 * MASSIMIZZA un punteggio che può essere NEGATIVO: la sentinella -1
 * non sarebbe sicura. Si usa quindi un array booleano {@code computed}.
 * <p>Top-down con memoizzazione: O(nm) tempo e spazio, stack O(n+m).
 */
public class GlobalAlignmentSolver {
   private final int MATCH = +1;
   private final int MISMATCH = -1;
   private final int GAP = -1;

   private final String x, y;
   private final int[][] memo;
   private final boolean[][] computed;
   private boolean solved;

   /**
    * Inizializza un nuovo risolutore per la coppia di stringhe.
    *
    * @param x prima stringa
    * @param y seconda stringa
    * @throws NullPointerException     se una stringa è null
    * @throws IllegalArgumentException se contiene il simbolo riservato '-'
    */
   public GlobalAlignmentSolver(String x, String y) {
      if (x == null || y == null)
         throw new NullPointerException("stringhe null");
      if (x.indexOf('-') >= 0 || y.indexOf('-') >= 0)
         throw new IllegalArgumentException("'-' riservato ai gap");
      this.x = x;
      this.y = y;
      memo = new int[x.length() + 1][y.length() + 1];
      computed = new boolean[x.length() + 1][y.length() + 1];
   }

   /**
    * Risolve il problema; le chiamate successive non ricalcolano nulla.
    */
   public void solve() {
      if (!solved) {
         score(x.length(), y.length());
         solved = true;
      }
   }

   /**
    * Restituisce un valore calcolato oppure uno stato del risolutore.
    *
    * @return il massimo punteggio globale
    * @throws IllegalStateException se solve non è stato chiamato
    */
   public int getOptimalScore() {
      requireSolved();
      return memo[x.length()][y.length()];
   }

   /**
    * Restituisce un valore calcolato oppure uno stato del risolutore.
    *
    * @return uno dei possibili allineamenti globali ottimi
    * @throws IllegalStateException se solve non è stato chiamato
    */
   public AlignmentResult getOneOptimalAlignment() {
      requireSolved();
      StringBuilder a = new StringBuilder(), b = new StringBuilder();
      traceBack(x.length(), y.length(), a, b);
      return new AlignmentResult(a.reverse().toString(), b.reverse()
            .toString(), getOptimalScore());
   }

   private void requireSolved() {
      if (!solved) throw new IllegalStateException("chiamare solve prima");
   }

   /**
    * TO DO 3 (obbligatorio). Restituire S(i,j) usando ricorsione memoizzata.
    * Prima controllare computed[i][j]; scrivere memo e impostare computed
    * anche nei casi base. NON usare -1 per marcare valori assenti!
    *
    * @param i lunghezza prefisso di x
    * @param j lunghezza prefisso di y
    * @return migliore punteggio sui prefissi
    */
   private int score(int i, int j) {
      if (computed[i][j])
         return memo[i][j];
      if (i == 0) {
         for (int k = j; k >= 0; k--) {
            memo[i][k] = -k;
            computed[i][k] = true;
         }
         return memo[i][j];
      }
      if (j == 0) {
         for (int k = i; k >= 0; k--) {
            memo[k][j] = -k;
            computed[k][j] = true;
         }
         return memo[i][j];
      }
      if (!computed[i - 1][j])
         memo[i - 1][j] = score(i - 1, j);
      if (!computed[i][j - 1])
         memo[i][j - 1] = score(i, j - 1);
      if (!computed[i - 1][j - 1])
         memo[i - 1][j - 1] = score(i - 1, j - 1);
      int match = x.charAt(i - 1) == y.charAt(j - 1) ? +MATCH : +MISMATCH;
      memo[i][j] = Math.max(Math.max(memo[i - 1][j] + GAP, memo[i][j - 1] + GAP), memo[i - 1][j - 1] + match);
      computed[i][j] = true;
      return memo[i][j];
   }

   /**
    * TO DO 4 (obbligatorio). Risalire fino a (0,0) seguendo solo transizioni
    * che realizzano il punteggio ottimo. Preferenza a parità: diagonale,
    * poi alto, poi sinistra. Durante la risalita inserire simboli alla fine
    * dei builder; il metodo pubblico li invertirà.
    *
    * @param i prefisso residuo x @param j prefisso residuo y
    * @param a prima riga rovesciata @param b seconda riga rovesciata
    */
   private void traceBack(int i, int j, StringBuilder a, StringBuilder b) {
      if (i == 0 && j == 0)
         return;
      if (i == 0) {
         for (; j > 0; j--) {
            a.append('-');
            b.append(y.charAt(j - 1)); //.toLowerCase()
         }
         return;
      }
      if (j == 0) {
         for (; i > 0; i--) {
            a.append(x.charAt(i - 1)); //.toLowerCase()
            b.append('-');
         }
         return;
      }
      int diag = memo[i - 1][j - 1];
      int up = memo[i - 1][j];
      int left = memo[i][j - 1];
      int matchOrNot = (x.charAt(i - 1) == y.charAt(j - 1) ? MATCH : MISMATCH);
      if (diag + matchOrNot >= up + GAP && diag + matchOrNot >= left + GAP) {
         if (x.charAt(i - 1) == y.charAt(j - 1)) {
            a.append(x.charAt(i - 1));
            b.append(y.charAt(j - 1));
         } else {
            a.append(x.charAt(i - 1)); //.toLowerCase()
            b.append(y.charAt(j - 1)); //.toLowerCase()
         }
         traceBack(i - 1, j - 1, a, b);
      } else if (memo[i - 1][j] >= memo[i][j - 1]) {
         a.append(x.charAt(i - 1)); //.toLowerCase()
         b.append('-');
         traceBack(i - 1, j, a, b);
      } else {
         a.append('-');
         b.append(y.charAt(j - 1)); //.toLowerCase()
         traceBack(i, j - 1, a, b);
      }
   }

   static void main(String[] args) {
      GlobalAlignmentSolver g;
      g = new GlobalAlignmentSolver("ALBERO", "LABBRO");
      g.solve();
      System.out.println("SIMILARITÀ GLOBALE: " + g.getOneOptimalAlignment());
      g = new GlobalAlignmentSolver("ALBERO", "LABRADOR");
      g.solve();
      System.out.println("SIMILARITÀ GLOBALE: " + g.getOneOptimalAlignment());
      g = new GlobalAlignmentSolver("GATTO", "ABITATO");
      g.solve();
      System.out.println("SIMILARITÀ GLOBALE: " + g.getOneOptimalAlignment());
      g = new GlobalAlignmentSolver("ABC", "");
      g.solve();
      System.out.println("SIMILARITÀ GLOBALE: " + g.getOneOptimalAlignment());
      g = new GlobalAlignmentSolver("BACABCAA", "ABBABC");
      g.solve();
      System.out.println("SIMILARITÀ GLOBALE: " + g.getOneOptimalAlignment());
   }
}