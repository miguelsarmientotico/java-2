/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pack;

import java.util.Enumeration;
import java.util.TreeSet;
import javax.swing.tree.TreeNode;

/**
 *
 * @author Eduardo
 * @param <E>
 */
public class MyTree<E> extends TreeSet<E>{
    
    
    private static interface Nodo{
        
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
