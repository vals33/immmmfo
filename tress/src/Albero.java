
import java.util.function.Consumer;

public class Albero <T> {

    
    private class NodoAlbero{
        private T dato;
        private NodoAlbero Sx;
        private NodoAlbero Dx;
        public NodoAlbero(T dato){
            this.dato = dato;
            this.Sx = null;
            this.Dx = null;
        }
        public T getDato() {
            return dato;
        }

        public void setDato(T dato) {
            this.dato = dato;
        }
        public NodoAlbero getSx() {
            return Sx;
        }

        public NodoAlbero getDx() {
            return Dx;
        }
        
    }

    private NodoAlbero ricercaBFS ( T dato) throws IllegalAccessException{
        if(dato==null) throw new IllegalAccessException();
        if(this.radice == null) return null;
        Coda <NodoAlbero> aux = new Coda<>();
        aux.enqueque(this.radice);
        while(!aux.isempty()){
            NodoAlbero estratto = aux.dequeque();
            if(estratto.getDato().equals(dato)){
                return estratto;
            }
            estratto.getSx().forEach(n-> aux.enqueue(n));
        }
        return null;
    }

    public boolean inserisciBFS(T nuovo, T padre){
        if(nuovo==null) throw new IllegalArgumentException("g");
        if(padre==null){
            NodoAlbero salvaRadice = this.radice;
            this.radice.aggiungiSx(salvaRadice);
            return true;
        }
        NodoAlbero nPadre = this.ricercaBFS(padre);
        if(nPadre!=null){
            nPadre.aggiungiSx(new NodoAlbero(nuovo));
            return true;
        }
        return false;
    }
    
    private NodoAlbero radice;
    
    
    public void preordine (Consumer <T> c){
        this.preordineAux(c, this.radice);
    }

    private void preordineAux(Consumer <T> c, NodoAlbero n){
        if(n==null){
            return;
        }
        c.accept(n.getDato());
        preordineAux(c, n.getSx());
        preordineAux(c, n.getDx());
    }

    
}
