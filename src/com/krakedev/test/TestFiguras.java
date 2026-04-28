package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Triangulo;

public class TestFiguras {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Figura figura = new Figura("FIGURA","VERDE");
		Cuadrado cuadrado = new Cuadrado("CUADRADO","AZUL");
		Triangulo triangulo = new Triangulo("TRIANGULO","NARANJA");
		
		System.out.println("----FIGURA----");
		System.out.println(figura);
		System.out.println("----CUADRADO----");
		System.out.println(cuadrado);
		System.out.println("----TRIANGULO----");
		System.out.println(triangulo);
	}

}
