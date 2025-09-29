package ar.edu.unlam.pb2.test;

import static org.junit.Assert.*;

import java.util.List;

import org.junit.Before;
import org.junit.Test;

import ar.edu.unlam.pb2.dominio.Inventario;
import ar.edu.unlam.pb2.dominio.Libro;
import ar.edu.unlam.pb2.dominio.MaterialBiblioteca;

public class InventarioTest {

	private Inventario inventario;
	private Libro libro;
	private Libro libro90s;
	private Libro libro80s;
	private Libro libro70s;

	@Before

	public void SetUp() {
		inventario = new Inventario();
	    libro = new Libro("La era del rock", "Juan Perez", 1995, "L001", "Música", "123-456");
	    libro90s = new Libro("La era de los 90s", "Juan Perez", 1995, "L001", "Música", "123-456");
	    libro80s = new Libro("La era de los 90s", "Juan Perez", 1995, "L001", "Música", "123-456");
	    libro70s = new Libro("La era de los 90s", "Juan Perez", 1995, "L001", "Música", "123-456");

	}

	@Test
	public void queSePuedaAgregarUnLibro() {


		inventario.agregarMaterial(libro, 5);
		Integer valorEsperado = 5;
		Integer valorObtenido = inventario.getStock(libro);
		assertEquals(valorEsperado, valorObtenido);
	}

	@Test
	public void queSePuedaActualizarElStock() {
		inventario.agregarMaterial(libro, 5);
		inventario.actualizarStock(libro, -2);
		Integer valorEsperado = 3;
		assertEquals(Integer.valueOf(valorEsperado), inventario.getStock(libro));
	}

	@Test
	public void queSePuedaQueAlTenerVariosLibrosYconsultePorUnoDevuelvaLaCantidadCorrecta() {
		inventario.agregarMaterial(libro90s, 5);
		inventario.agregarMaterial(libro80s, 2);
		assertEquals(Integer.valueOf(2), inventario.getStock(libro80s));
	}

	@Test
	public void queSePuedaEliminarUnLibro() {
		inventario.eliminarMaterial(libro90s);
		inventario.eliminarMaterial(libro80s);
		assertEquals(Integer.valueOf(0), inventario.getStock(libro80s));
	}
	
	@Test
	public void veriicarSiElLibroExiste() {
		inventario.agregarMaterial(libro80s, 0);
		assertTrue(inventario.existeMaterial(libro80s));
	}
	
	@Test
	public void veriicarSiElLibroExisteYSiTieneStock() {
		inventario.agregarMaterial(libro90s, 0);
		inventario.agregarMaterial(libro80s, 1);
		assertTrue(inventario.estaDisponible(libro80s));
		assertFalse(inventario.estaDisponible(libro90s));
	}
	
	@Test
	public void consultarTodosLosLibrosDisponibles() {
		inventario.agregarMaterial(libro90s, 2);
		inventario.agregarMaterial(libro80s, 3);
		inventario.agregarMaterial(libro70s, 0);
		
		List<MaterialBiblioteca> disponibles = inventario.getMaterialesDisponibles();
 		
		assertFalse(disponibles.contains(libro70s));
		assertTrue(disponibles.contains(libro80s));
		assertTrue(disponibles.contains(libro90s));
	}
	
	

}
