import java.util.*;
public class NodoHash<E> implements NodoBase<E>{
  private E dato;
  private MyHash<E> hash;
  private int altura;
  private static int size=5;
  public class MyHash<E>implements Comparable<E>{
    Hashtable<Integer,E> myHash;
    E dato;
    int size;
    int cont=1;
    int altura=0;
    MyHash(int size){
      this.size=size;
      myHash=new Hashtable<Integer,E>(size);
    }

    public boolean add(E dato){
      int aux=cont;
      myHash.put(cont,dato);
      while(aux>1){
        aux--;
        E auxE=myHash.get(aux);
        //if(dato.compareTo(auxE)==1){
          myHash.put(aux,dato);
          myHash.put(cont,auxE);
        //}
      }
      cont++;
      return true;
    }

    public E getDato(){
      return dato;
    }

    public boolean isEmpty(){
      return myHash.isEmpty();
    }

    public int compareTo(E e){
      return 0;
    }


  }

  NodoHash(){
    this.dato=null;
    hash=new MyHash<E>(size);
  }

  NodoHash(E dato){
    /*
       @post altura>=0
    */
    this.dato=dato;
  }

  public int compareTo(E e){
    return 0;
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
