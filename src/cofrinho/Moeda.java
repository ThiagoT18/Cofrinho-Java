/**
 * 
 */
package cofrinho;

/**
 * 
 */

//Classe abstrata que representa uma moeda genérica
public abstract class Moeda {
 // Atributo comum a todas as moedas
 protected double valor;

 // Construtor que recebe o valor da moeda
 public Moeda(double valor) {
     this.valor = valor;
 }

 // Método abstrato: cada moeda vai mostrar sua própria informação
 public abstract void info();

 // Método abstrato: cada moeda sabe como converter seu valor para Real
 public abstract double converter();
}