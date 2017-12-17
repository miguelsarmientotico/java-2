import java.util.*;
public class NodoHash<E> implements NodoBase<E>{
  private E dato;
  private int altura;

  NodoHash(){
    this.dato=null;
  }

  NodoHash(E dato){
    this.dato=dato;
  }
  public E getDato(){
    return dato;
  }
  public void setDato(E dato){
    this.dato=dato;
  }
  public boolean isEmpty(){
    return true;
  }
  public int getAltura(){
    return altura;
  }
  public void setAltura(int altura){
    this.altura=altura;
  }
}
