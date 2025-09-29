package ar.edu.unlam.pb2.dominio;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Inventario {

	private Map<MaterialBiblioteca, Integer> stock;

	public Inventario() {
		this.stock = new HashMap<>();
	}

	public void agregarMaterial(MaterialBiblioteca material, Integer cantidad) {
		this.stock.put(material, this.stock.getOrDefault(material, 0) + cantidad);
	}

	public Integer getStock(MaterialBiblioteca material) {
		return this.stock.getOrDefault(material, 0);
	}

	public Integer getStockPorCodigo(String codigo) {
		for (Map.Entry<MaterialBiblioteca, Integer> entrada : stock.entrySet()) {
			if (entrada.getKey().getCodigo().equals(codigo)) {
				return entrada.getValue();
			}
		}
		return 0;
	}

	public void actualizarStock(MaterialBiblioteca material, Integer cantidad) {
		Integer valorActual = this.stock.getOrDefault(material, 0);
		this.stock.put(material, valorActual + cantidad);
	}

	public void eliminarMaterial(MaterialBiblioteca material) {
		this.stock.remove(material);
	}

	public boolean existeMaterial(MaterialBiblioteca material) {
		return this.stock.containsKey(material);
	}

	public boolean estaDisponible(MaterialBiblioteca material) {
		return this.stock.getOrDefault(material, 0) > 0;
	}

	public List<MaterialBiblioteca> getMaterialesDisponibles() {
		List<MaterialBiblioteca> disponibles = new ArrayList<>();
		for (Map.Entry<MaterialBiblioteca, Integer> entrada : this.stock.entrySet()) { // creo una variable entrada tipo
																						// Map y
																						// recorre todo el stock
			if (entrada.getValue() > 0) {
				disponibles.add(entrada.getKey());
			}
		}
		return disponibles;
	}
}
