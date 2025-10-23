public class Contador {
    int inicio;
    int fin;

    public Contador(int inicio, int fin) {
        this.inicio = inicio;
        this.fin = fin;
    }

    public void contar() {
        int i = inicio;
        while (i <= fin) {
            System.out.println(i);
            i++;
        } 
    }

    public int sumar() {
        int suma = 0;
        for (int i = inicio; i <= fin; i++) {
            suma += i;
        }
        return suma;
    }
}


