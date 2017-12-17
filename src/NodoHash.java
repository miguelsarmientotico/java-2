import java.util.*;
public class NodoHash<E> implements NodoBase<E>{
  private E dato;
  public E getDato(){
    return dato;
  }
  public void setDato(E dato){
    this.dato=dato;
  }
  public boolean isEmpty(){
    return true;
  }
}
