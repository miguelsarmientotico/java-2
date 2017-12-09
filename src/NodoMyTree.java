/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Eduardo
 */
public abstract class NodoMyTree {

    private Dato interno;
    private NodoMyTree childIzq;
    private NodoMyTree childDer;

    public boolean isLeaf(){
        return childIzq==null&&childDer==null; 
    }
    public Dato getDato(){return interno;}

}