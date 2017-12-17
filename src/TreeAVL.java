import java.util.*;

public class TreeAVL<E> implements Tree<E>{
  NodoBase raiz;
  TreeAVL(){
    raiz=new NodoHash();
  }
  public boolean add(E e){
    return true;
  }



  public boolean isEmpty(){
    return raiz!=null;
  }

}
