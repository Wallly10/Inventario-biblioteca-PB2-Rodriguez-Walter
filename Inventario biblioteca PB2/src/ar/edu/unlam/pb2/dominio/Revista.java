package ar.edu.unlam.pb2.dominio;

public class Revista extends MaterialBiblioteca {
	private Integer numeroEdicion;
	private String mes;

	public Revista(String titulo, String autor, Integer anio, String codigo, Integer numeroEdicion, String mes) {
		super(titulo, autor, anio, codigo);
		this.numeroEdicion = numeroEdicion;
		this.mes = mes;
	}

	public Integer getNumeroEdicion() {
		return numeroEdicion;
	}

	public String getMes() {
		return mes;
	}

	@Override
	public String getDescripcion() {
		return "Revista: " + titulo + " (" + mes + " " + anioPublicacion + ") - Edición " + numeroEdicion;
	}
}