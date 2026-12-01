package matrice;

public class ThreadSom extends Thread {

    int[] t = null;   // ligne de la matrice
    int index;        // numéro de la ligne traitée
    int som = 0;      // somme calculée par ce thread

    public ThreadSom(int[] t, int index) {
        super("T-Ligne-" + index);   // nom explicite du thread
        this.t = t;
        this.index = index;
    }

    @Override
    public void run() {
        System.out.println("[START] " + getName() + " -> traite la ligne " + index);

        for (int i = 0; i < t.length; i++) {
            som += t[i];
            try {
                // pause aléatoire courte 
                Thread.sleep(30 );
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println("[END] " + getName() + " -> ligne " + index + " somme = " + som);
    }
}