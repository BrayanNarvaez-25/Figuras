package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Graficador;
import com.krakedev.figuras.Rectangulo;
import com.krakedev.figuras.TrianguloRectangulo;

public class TestPerimetro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Cuadrado cuadrado = new Cuadrado("CUADRADO","AZUL",4);
		Rectangulo rectangulo = new Rectangulo("RECTANGULO","NEGRO",2,2);
		Figura figura = new Figura("FIGURA","VERDE");
		TrianguloRectangulo trianguloRectangulo = new TrianguloRectangulo("TRIANGULORECTANGULO","ROSADO",4,5);
		
		System.out.println("Perimetro del cuadrado: "+cuadrado.calcularPerimetro());
		System.out.println("Perimetro del rectangulo: "+rectangulo.calcularPerimetro());
		System.out.println("Perimetro del figura: "+figura.calcularPerimetro());
	
		System.out.println("-----------------------------------");
		
		Graficador graficador = new Graficador();
		graficador.graficar(figura);
		graficador.graficar(cuadrado);
		graficador.graficar(rectangulo);
		graficador.graficar(trianguloRectangulo);
		
	}

}
