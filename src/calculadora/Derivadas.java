/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculadora;

import org.lsmp.djep.djep.DJep;
import org.nfunk.jep.Node;
import org.nfunk.jep.ParseException;

public class Derivadas {
    private DJep djep;
    private Node nodoFuncion;
    private Node nodoDerivada;

    public Derivadas() {
        djep = new DJep();
        djep.addStandardFunctions();
        djep.addStandardConstants();
        djep.addComplex();
        djep.setAllowUndeclared(true);
        djep.setAllowAssignment(true);
        djep.setImplicitMul(true); // para interpretar 3x como 3*x
        djep.addStandardDiffRules();
    }

    public Node derivar(String funcion) throws ParseException {
        nodoFuncion = djep.parse(funcion);
        Node diff = djep.differentiate(nodoFuncion, "x");
        nodoDerivada = djep.simplify(diff);
        return nodoDerivada;
    }

    public String getFuncionDerivada(Node nodo) {
        String res = djep.toString(nodo);
        // limpieza del resultado
        res = res.replace("*", "");              // quitar asteriscos
        res = res.replaceAll("\\.0(?![0-9])", ""); // quitar .0
        return res;
    }

    void setFuncionADerivar(String funcion) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void derivada() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
