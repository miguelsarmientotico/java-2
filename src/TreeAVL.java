import java.util.*;

public class TreeAVL<E> implements Tree<E>{
  NodoBase<E> raiz;
  TreeAVL(){
    raiz=new NodoHash<E>();
  }
  public boolean add(E e){

  
    assert(raiz.getAltura()==0);
    raiz.add(e);
    return true;
  }
  public NodoBase<E> insertar(E e){
    //if(altura==0)
    raiz.add(e);

    return new NodoBinary<E>();
  }

  public boolean find(E e){
    return true;
  }

  public boolean isEmpty(){
    return raiz!=null;
  }
  
  public void rotacionSimpleDer(){
  
  }

  public void rotacionSimpleIzq(){
  
  }

  public void rotacionDobleDer(){
    
  }

  public void rotacionDobleIzq(){
  
  }
}
