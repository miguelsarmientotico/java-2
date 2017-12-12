import java.util.*;

public class TreeAVL<E extends CompareTo<E>>{
  Nodo raiz;
  TreeAVL(){
    raiz=new Nodo();
  }
  boolean add(E e){
    try{
      if(raiz.compareTo(e)==0)
        insertar(raiz.getChildDer,e)
      
      if(raiz.compareTo(e)==-1) 
        insertar(raiz.getChildDer,e)
      
      if(raiz.compareTo(e)==1)
        insertar(raiz.getChildIzq,e)
      
    }
    catch(Exception error){
      raiz.setDato(e);
    }
  }

  boolean isEmpty(){
    return raiz==null;
  }

  int compareTo(E e){
    if((Integer)raiz.getDato()==(Integer)e)
      return 0;

    if((Integer)raiz.getDato()<(Integer)e)
      return -1;

    if((Integer)raiz.getDato()>(Integer)e)
      return 1;

  }

}
