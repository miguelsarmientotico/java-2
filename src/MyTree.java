/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */


import java.util.Enumeration;
import java.util.TreeSet;
import javax.swing.tree.TreeNode;

/**
 *
 * @author Eduardo
 * @param <E>
 */
public class MyTree<E> extends TreeSet<E>{
    
    
    private static interface Dato<E> {
        public boolean add(E elemento);
        public boolean findElemento(E elemnto);
        public Dato<E>[] divicion();
    }
    
    private static  abstract class Nodo {
        
        private Dato interno;
        private Nodo childIzq;
        private Nodo childDer;
        
        public boolean isLeaf(){
            return childIzq==null&&childDer==null; 
        }
        public Dato getDato(){return interno;}
        
    }
    
        
    @Override
    public boolean isEmpty(){
        return false;
    };

    @Override
    public boolean add(E e){
        return false;
    }
    
    
    
}
