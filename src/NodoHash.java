import java.util.*;
public class NodoHash<E> implements NodoBase<E>{
  private E dato;
  private MyHash<E> Hash;
  private int altura;
  private static int size=5;
  public class MyHash<E>{
    HashSet<E> myHash;
    E dato;
    int size;
    int cont=1;
    int altura=0;
    MyHash(int size){
      this.size=size;
      myHash=new HashSet<E>(size);
    }

    public boolean add(E dato){
      int aux=cont;
      myHash.add(dato);
      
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
    Hash=new MyHash<E>(size);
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

  public MyHash<E> getMyHash(){
    return Hash;
  }

  public boolean add(E e){
    return Hash.add(e);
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
