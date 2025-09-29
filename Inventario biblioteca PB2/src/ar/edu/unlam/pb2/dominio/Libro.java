package ar.edu.unlam.pb2.dominio;

public class Libro extends MaterialBiblioteca {
	private String genero;
	private String isbn;

	public Libro(String titulo, String autor, Integer anio, String codigo, String genero, String isbn) {
		super(titulo, autor, anio, codigo);
		this.genero = genero;
		this.isbn = isbn;
	}

	public String getGenero() {
		return genero;
	}

	public String getIsbn() {
		return isbn;
	}

	@Override
	public String getDescripcion() {
		return "Libro: " + titulo + " de " + autor + " (" + anioPublicacion + ") - ISBN: " + isbn;
	}
}
