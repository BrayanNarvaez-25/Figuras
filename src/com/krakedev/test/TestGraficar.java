package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Graficador;
import com.krakedev.figuras.Rectangulo;
import com.krakedev.figuras.Triangulo;

public class TestGraficar {

	public static void main(String[] args) {
		Graficador graficador = new Graficador();
		Figura figura = new Figura("FIGURA","VERDE");
		Cuadrado cuadrado = new Cuadrado("CUADRADO","AZUL");
		Triangulo triangulo = new Triangulo("TRIANGULO","NARANJA");
		Rectangulo rectangulo = new Rectangulo("RECTANGULO","NEGRO");
		
		graficador.graficar(figura);
		graficador.graficar(cuadrado);
		graficador.graficar(triangulo);
		graficador.graficar(rectangulo);
	}

}
