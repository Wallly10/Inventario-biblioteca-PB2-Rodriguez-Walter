package ar.edu.unlam.pb2.test;

import static org.junit.Assert.*;
import ar.edu.unlam.pb2.dominio.Libro;
import ar.edu.unlam.pb2.dominio.MaterialBiblioteca;
import ar.edu.unlam.pb2.dominio.Revista;

import org.junit.Test;

public class MaterialTest {

	  @Test
	    public void queUnMaterialTengaTituloYAutor() {
	        MaterialBiblioteca libro = new Libro("Cien años de soledad", "Gabriel García Márquez", 1967, "L010", "Novela", "321-654");

	        assertEquals("Cien años de soledad", libro.getTitulo());
	        assertEquals("Gabriel García Márquez", libro.getAutor());
	    }
	  
	    @Test
	    public void queSePuedaUsarPolimorfismoConLibroYRevista() {
	        MaterialBiblioteca material1 = new Libro("El Quijote", "Cervantes", 1605, "L100", "Novela", "111-111");
	        MaterialBiblioteca material2 = new Revista("National Geographic", "Varios", 2022, "R200", 500, "NatGeo");

	        assertTrue(material1 instanceof Libro);
	        assertTrue(material2 instanceof Revista);

	        assertTrue(material1.getDescripcion().contains("Libro"));
	        assertTrue(material2.getDescripcion().contains("Revista"));
	    }

	    @Test
	    public void queDosMaterialesConMismoCodigoSeanIguales() {
	        MaterialBiblioteca libro = new Libro("Titulo A", "Autor A", 2000, "X001", "Novela", "111-111");
	        MaterialBiblioteca revista = new Revista("Titulo B", "Autor B", 2005, "X001", 10, "Enero");
	        
	        
	        assertEquals(libro.getCodigo(), revista.getCodigo()); 
	    }
}
