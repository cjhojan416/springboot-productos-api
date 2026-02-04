package service;

import model.Producto;
import org.springframework.stereotype.Service;
import repository.ProductoRepository;

import java.util.List;

@Service
public class ProductService     {  private final ProductoRepository repository;

    public ProductService(ProductoRepository repository) {
        this.repository = repository;
    }

    public List<Producto> listar() {
        return repository.findAll();
    }

    public Producto guardar(Producto producto) {
        return repository.save(producto);
    }

    public Producto obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    public Producto comprar(Long id) {
        Producto producto = obtenerPorId(id);

        if (producto.getCantidad() <= 0) {
            throw new RuntimeException("No hay stock disponible");
        }

        producto.setCantidad(producto.getCantidad() - 1);
        return repository.save(producto);
    }

    public Producto reabastecer(Long id, int cantidad) {
        Producto producto = obtenerPorId(id);
        producto.setCantidad(producto.getCantidad() + cantidad);
        return repository.save(producto);
    }
}
