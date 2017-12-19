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
    /*

       @pre dato!=null
       @post altura >=0
    */
    return dato;
  }
  
  public void setDato(E dato){

    this.dato=dato;
  }
  
  public int getAltura(){
    /*
       pre altura>=0
     */
    return altura;
  }

  public void setAltura(int altura){
    this.altura=altura;
  }

  public NodoBinary getChildDer(){
    /**
    @pre childDer != null
    */
    this.altura=altura;
    return childDer;
  }
  
  public void setChildDer(NodoBinary childDer){
    this.childDer=childDer;
  }


  public NodoBinary getChildIzq(){
    
    /**
    @pre childIzq != null
    */
    this.altura=altura;
    return childIzq;
  }
  
  public void setChildIzq(NodoBinary childIzq){
    this.childIzq=childIzq;
  }

  public boolean isEmpty(){

    /*
    @pre altura >= 0
    */
    this.altura=altura;
    return dato!=null;
  }
}
