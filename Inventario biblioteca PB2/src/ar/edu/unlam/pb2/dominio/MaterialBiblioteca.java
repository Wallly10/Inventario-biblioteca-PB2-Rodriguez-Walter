package ar.edu.unlam.pb2.dominio;

import java.util.Objects;

public abstract class MaterialBiblioteca {
	protected String titulo;
	protected String autor;
	protected Integer anioPublicacion;
	protected String codigo;

	public MaterialBiblioteca(String titulo, String autor, Integer anioPublicacion, String codigo) {
		this.titulo = titulo;
		this.autor = autor;
		this.anioPublicacion = anioPublicacion;
		this.codigo = (codigo == null) ? null : codigo.trim().toUpperCase();
		;
	}

	public abstract String getDescripcion();

	public String getCodigo() {
		return codigo;
	}

	public String getTitulo() {
		return titulo;
	}

	public String getAutor() {
		return autor;
	}

	public Integer getAnioPublicacion() {
		return anioPublicacion;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		MaterialBiblioteca other = (MaterialBiblioteca) obj;
		return Objects.equals(codigo, other.codigo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(codigo);
	}

}
