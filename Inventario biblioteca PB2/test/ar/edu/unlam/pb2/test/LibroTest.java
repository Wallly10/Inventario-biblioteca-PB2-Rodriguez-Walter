package ar.edu.unlam.pb2.test;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import ar.edu.unlam.pb2.dominio.Libro;

public class LibroTest {

	  private Libro libro;

	    @Before
	    public void setUp() {
	        libro = new Libro("La era del rock", "Juan Perez", 1995, "L001", "Música", "123-456");
	    }

	    @Test
	    public void queDosLibrosConMismoCodigoSeanIguales() {
	        Libro libro2 = new Libro("Otro titulo", "Otro autor", 2000, "L001", "Novela", "999-999");
	        assertEquals(libro, libro2);
	    }

	    @Test
	    public void queDosLibrosConDistintoCodigoNoSeanIguales() {
	        Libro libro2 = new Libro("Otro titulo", "Otro autor", 2000, "L999", "Novela", "999-999");
	        assertNotEquals(libro, libro2);
	    }
	    
	    @Test
	    public void queSeGenereDescripcionCorrecta() {
	        String descripcion = libro.getDescripcion();
	        assertTrue(descripcion.contains("Libro: La era del rock"));
	        assertTrue(descripcion.contains("Juan Perez"));
	        assertTrue(descripcion.contains("1995"));
	        assertTrue(descripcion.contains("ISBN: 123-456"));
	    }
}
