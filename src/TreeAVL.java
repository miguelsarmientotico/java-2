import java.util.*;

public class TreeAVL<E extends Comparable<E>> implements Tree<E>{
  NodoBase<E> raiz;
  TreeAVL(){
    /*
     @pre raiz==null
     @pre raiz!=null
     */
    assert(raiz==null);
    raiz=new NodoHash<E>();
  }
  public boolean add(E e){
    /*
      @pre raiz.getAltura>=0
    */
    assert(raiz.getAltura()>=0);
    return insertar(raiz,e);
  }
  public boolean insertar(NodoBase<E> raiz,E e){
    if(raiz.getAltura()==0)
      /*
        @pre raiz.getAltura()==0; 
      */
      assert(raiz.getAltura==0);
      return insertarHash((NodoHash<E>)raiz,e);
    else{
      if(raiz.getDato().compareTo(e)==-1){
        /*
          @pre raiz.getAltura()>0 
        */
        assert(raiz.getAltura>0);
        return insertar(((NodoBinary<E>)raiz).getChildDer(),e);
      }
      if(raiz.getDato().compareTo(e)==1){
         /*
          @pre raiz.getAltura()>0 
        */
        assert(raiz.getAltura>0);
        return insertar(((NodoBinary<E>)raiz).getChildIzq(),e);
      }
      else
        return false;
    }
  }

  public boolean insertarHash(NodoHash<E> hash, E e){
    return hash.add(e); 
  }
  public boolean find(E e){
    return true;
  }

  public boolean isEmpty(){
    return raiz!=null;
  }
  
  public void rotacionSimpleDer(NodoBinary raiz){
    NodoBinary q=raiz.getChildIzq();
    raiz.setChildIzq(q.getChildDer());
    q.setChildDer(raiz);
    raiz=q;
  }

  public void rotacionSimpleIzq(NodoBinary raiz){ 
    NodoBinary q=raiz.getChildDer();
    raiz.setChildDer(q.getChildIzq());
    q.setChildIzq(raiz);
    raiz=q;
  }

  public void rotacionDobleDer(NodoBinary raiz){
    NodoBinary q=raiz.getChildIzq();
    NodoBinary r=q.getChildDer();
    q.setChildDer(r.getChildIzq());
    r.setChildIzq(q);
    r.setChildDer(raiz);
    raiz=r;

  }

  public void rotacionDobleIzq(NodoBinary raiz){
    NodoBinary q=raiz.getChildDer();
    NodoBinary r=q.getChildIzq();
    q.setChildIzq(r.getChildDer());
    r.setChildDer(q);
    r.setChildIzq(raiz);
    raiz=r;
  }
}
