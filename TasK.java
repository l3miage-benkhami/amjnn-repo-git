public class TasK {
    int[] tab;
    int size = 0;
    int K;

    public TasK(int K, int[] elems) {
        this.K = K;
        tab = new int[elems.length * K];
        build(elems);
    }
    
    public void build(int[] elems) {
        // Copier les elements dans le tableau local tab, et puis utiliser entasser pour rendre le tableau 
        // un tas.
        size = 0;

        for(int i = 0; i < elems.length; i++){
            tab[i] = elems[i];
            size++;
        }

        for(int i = size / K; i >= 0; i-- ) {
            entasser(i);
        }
    }

    public void ajouter(int e) {
        tab[size++] = e; // On ajouter le nouveau element à la fin
        int i = size - 1;
        while(i > 0) {
            // Pour retrouver l'indice du pere, il faut faire -> (indice_fils - 1) / K
            int parent = (i - 1)/K;
            if (tab[i] < tab[parent]) break;
            echanger(i, parent);
            i = parent;
        }
    }

    public int suppMax() {
        int max = tab[0];
        tab[0] = tab[size - 1];
        size--;
        entasser( 0);
        return max;
    }


    public void entasser(int i) {
        // Boucle sur tous les fils
        // Prends l'indice du max entre le pere et ses fils
        // Si le pere n'est pas le max, echange avec le max et appel la fonction sur le max
        if (i < 0 || i > size - 1) return;

        int max = i;
        for (int j = 1; j <= K; j++) {
            int fils_j = K*i + j;
            if (fils_j < size && tab[fils_j] > tab[max])
                max = fils_j;
        }

        if (max != i) {
            echanger(i, max);
            entasser(max);
        }
    }

    public void echanger(int i, int max) {
        int temp = tab[max];
        tab[max] = tab[i];
        tab[i] = temp;
    }

    public int[] trier() {
        int[] originalArr = new int[tab.length]; // copier array pour preserver tas
        for(int i = 0; i < size; i++)
            originalArr[i] = tab[i];

        // trier avec supmax
        int[] tri = new int[size];
        int sizeMax = size;
        for (int i = 0; i < sizeMax; i++) {
            tri[i]=this.suppMax();
        }
        // restorer arr et size
        tab = originalArr;
        size = sizeMax;
        
        return tri;
    }
}