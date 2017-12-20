import java.util.*;

public class Test{
  public static void main(String[]args){
    Tree prueba = new TreeAVL<Integer>();
    assert(prueba!=null);
    
    assert(prueba.add(1));
    assert(prueba.add(2));
    assert(prueba.add(3));
    assert(prueba.add(4));
    assert(prueba.add(5));
      
    assert(prueba.getRaiz().getAltura()>0);

    assert(prueba.add(6));
    assert(prueba.add(7));
    assert(prueba.add(8));
    assert(prueba.add(9));
    assert(prueba.add(10));
      
    assert(prueba.getRaiz().getAltura()>0);
    assert(prueba.add(11));
    assert(prueba.add(12));
    assert(prueba.add(13));
    assert(prueba.add(14));
    assert(prueba.add(15));


  }
}
