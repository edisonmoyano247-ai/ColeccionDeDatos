/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.colecciondedatos;

/**
 *
 * Autor: Edison Moyano Teca
 */
import java.util.ArrayList;
public class ColeccionDeDatos {
public static void main(String[] args) {
    
    ArrayList<String> compras = new ArrayList<>();
    compras.add("Tomate");
    compras.add("Manzana");
    compras.add("Naranja");
    compras.add("Cafe");
    compras.add("Azucar");
    // He creado un programa en el que puede crear una lista de comparas y sepuede 
    // suprimir ya sea el número de la posisición del producto que no se desea 
    // o el producto en si ya descrito.
    System.out.println(compras);
  
    compras.remove("Tomate");
    compras.remove(3);
    //En este caso spolo me imprimiría el listado ceseario por lo cual le incremente que imprima la frase
    // "de todo el listado comprar unicamente:"
    System.out.println("De todo el listado comprar unicamente: " + compras); }
    }
