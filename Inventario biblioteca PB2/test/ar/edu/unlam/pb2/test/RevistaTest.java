package ar.edu.unlam.pb2.test;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import ar.edu.unlam.pb2.dominio.Revista;

public class RevistaTest {

	private Revista revista;
	private Revista revistaCiencia;

    @Before
    public void setUp() {
        revista = new Revista("Rolling Stone", "Varios", 2020, "R001", 250, "Diciembre");
        revistaCiencia = new Revista("Ciencia Hoy", "Varios", 2021, "R001", 120, "Enero");

    }

    @Test
    public void queSeCreeUnaRevistaConSusDatos() {
        assertEquals("Rolling Stone", revista.getTitulo());
        assertEquals("Varios", revista.getAutor());
        assertEquals(Integer.valueOf(2020), revista.getAnioPublicacion());
        assertEquals("R001", revista.getCodigo());
        assertEquals("Diciembre", revista.getMes());
        assertEquals(Integer.valueOf(250), revista.getNumeroEdicion());
    }

    @Test
    public void queDosRevistasConMismoCodigoSeanIguales() {
        Revista otra = new Revista("Otra", "Otro", 2021, "R001", 100, "Diciembre");
        assertEquals(revista, otra);
    }
    
    @Test
    public void queDosRevistasConDistintoCodigoNoSeanIguales() {
        Revista revista2 = new Revista("Otra", "Autor X", 2020, "R999", 99, "Otra Editorial");
        assertNotEquals(revista, revista2);
    }
    
    @Test
    public void queSeGenereDescripcionCorrecta() {
        String descripcion = revistaCiencia.getDescripcion();
        assertTrue(descripcion.contains("Revista: Ciencia Hoy"));
        assertTrue(descripcion.contains("Enero"));
        assertTrue(descripcion.contains("120"));
        assertTrue(descripcion.contains("2021"));
    }

}
