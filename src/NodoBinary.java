import java.util.*;
public class NodoBinary<E> implements NodoBase<E>{
  private E dato;
  private NodoBinary childDer;
  private NodoBinary childIzq;

  public E getDato(){
    return dato;
  }
  
  public void setDato(E dato){
    this.dato=dato;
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
    return true;
  }
}
