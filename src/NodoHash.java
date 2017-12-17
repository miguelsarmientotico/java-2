import java.util.*;
public class NodoHash<E> implements NodoBase<E>{
  private E dato;
  private MyHash<E> hash;
  private int altura;
  private static int size=5;
  public class MyHash<E>{
    Hashtable<Integer,E> myHash;
    E dato;
    int size;
    MyHash(int size){
      this.size=size;
      myHash=new Hashtable<Integer,E>(size);
    }

    public boolean add(E dato){
      //myHash.put(1,dato);
      return true;
    }

    public E getDato(){
      return dato;
    }

    public boolean isEmpty(){
      return myHash.isEmpty();
    }


  }

  NodoHash(){
    this.dato=null;
    hash=new MyHash<E>(size);
  }

  NodoHash(E dato){
    this.dato=dato;
  }
  public int getSize(){
    return size;
  }
  public void setSize(int size){
    this.size=size;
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
