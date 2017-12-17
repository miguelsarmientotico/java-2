import java.util.*;
public class NodoBinary<E> implements NodoBase<E>{
  private E dato;
  private NodoBinary childDer;
  private NodoBinary childIzq;
  private int altura;
  
  public NodoBinary(){
    dato=null;
  }
  
  public NodoBinary(E dato){
    this.dato=dato;
  }

  public E getDato(){
    return dato;
  }
  
  public void setDato(E dato){

    this.dato=dato;
  }
  
  public int getAltura(){
    return altura;
  }

  public void setAltura(int altura){
    this.altura=altura;
  }

  public NodoBinary getChildDer(){
    return childDer;
  }
  
  public void setChildDer(NodoBinary childDer){
    this.childDer=childDer;
  }


  public NodoBinary getChildIzq(){
    return childIzq;
  }
  
  public void setChildIzq(NodoBinary childIzq){
    this.childIzq=childIzq;
  }

  public boolean isEmpty(){
    return dato!=null;
  }
}
