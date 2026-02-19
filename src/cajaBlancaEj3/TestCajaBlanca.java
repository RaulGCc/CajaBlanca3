package cajaBlancaEj3;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class TestCajaBlanca {

	CajaBlanca compruebaMatricula = new CajaBlanca();
	@Test
	void CP1() {
		boolean resultadoEsperado = compruebaMatricula.compruebaMatricula(1, 'a', 'b','c');
		boolean resultadoObtenido = true;
		assertEquals(resultadoEsperado, resultadoObtenido);
	}
	
	void CP2() {
		boolean resultadoEsperado = compruebaMatricula.compruebaMatricula(0, 'a', 'b','c');
		boolean resultadoObtenido = false;
		assertEquals(resultadoEsperado, resultadoObtenido);
	}
	
	void CP3() {
		boolean resultadoEsperado = compruebaMatricula.compruebaMatricula(10000, 'a', 'b','c');
		boolean resultadoObtenido = false;
		assertEquals(resultadoEsperado, resultadoObtenido);
	}
	
	void CP4() {
		boolean resultadoEsperado = compruebaMatricula.compruebaMatricula(1, '%', 'b','c');
		boolean resultadoObtenido = false;
		assertEquals(resultadoEsperado, resultadoObtenido);
	}
	
	void CP5() {
		boolean resultadoEsperado = compruebaMatricula.compruebaMatricula(9999, 'a', ' ','c');
		boolean resultadoObtenido = false;
		assertEquals(resultadoEsperado, resultadoObtenido);
	}
	
	void CP6() {
		boolean resultadoEsperado = compruebaMatricula.compruebaMatricula(1, 'a', 'b','2');
		boolean resultadoObtenido = false;
		assertEquals(resultadoEsperado, resultadoObtenido);
	}

}
